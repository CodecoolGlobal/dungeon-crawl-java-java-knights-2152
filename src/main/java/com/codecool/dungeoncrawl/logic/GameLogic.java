package com.codecool.dungeoncrawl.logic;

import com.codecool.dungeoncrawl.data.Cell;
import com.codecool.dungeoncrawl.data.CellType;
import com.codecool.dungeoncrawl.data.GameMap;
import com.codecool.dungeoncrawl.data.actors.Actor;
import com.codecool.dungeoncrawl.data.actors.Player;

import java.util.HashMap;
import java.util.Map;

public class GameLogic {
    private GameMap map;
    private final Map<Integer, GameMap> maps = new HashMap<>();
    private final GameDatabaseManager databaseManager = new GameDatabaseManager();
    private int currentLevel;
    private Map<String, Integer> playerPosition;

    public GameLogic() {
        setCurrentLevel(1);
        databaseManager.createTableIfNotExists();
        this.playerPosition = new HashMap<>();
    }

    public double getMapWidth() {
        return map.getWidth();
    }

    public double getMapHeight() {
        return map.getHeight();
    }

    public void setup() {
    }

    public Cell getCell(int x, int y) {
        return map.getCell(x, y);
    }

    public int getPlayerHealth() {
        return map.getPlayer().getHealth();
    }

    public String getPlayerInventory() {
        return map.getPlayer().getItemsName();
    }

    public GameMap getMap() {
        return map;
    }

    public void checkSaveOrLoad() {
        Cell currentCell = map.getPlayer().getCell();
        if (currentCell.getType() == CellType.SAVE) {
            databaseManager.save(GameStateMapper.toGameState(currentLevel, maps));
        } else if (currentCell.getType() == CellType.LOAD) {
            loadSafeGame();
        }
    }

    public void loadSafeGame() {
        GameState state = databaseManager.load();

        if (state == null) {
            return;
        }

        RestoredGame restored = GameStateMapper.fromGameState(state);

        maps.clear();
        maps.putAll(restored.maps());

        currentLevel = restored.currentLevel();
        map = maps.get(currentLevel);
        setPlayerPosition(map.getPlayer().getX(), map.getPlayer().getY());
    }

    public int getPlayerDamage() {
        return map.getPlayer().getDamage();
    }

    public int getCurrentLevel() {
        return currentLevel;
    }

    public void setCurrentLevel(int level) {
        if (level < 1 || level > 3) {
            throw new IllegalArgumentException("The level must be between 1 and 3.");
        }

        this.map = maps.computeIfAbsent(level, MapLoader::loadMap);
        this.currentLevel = level;
    }

    public void changeLevel(int targetLevel) {
        validateLevelChange(targetLevel);

        GameMap sourceMap = map;
        GameMap targetMap = maps.computeIfAbsent(targetLevel, MapLoader::loadMap);
        Player player = sourceMap.getPlayer();
        Player defaultPlayer = targetMap.getPlayer();

        if (defaultPlayer != null) {
            defaultPlayer.getCell().setActor(null);
        }

        Cell entryCell = getEntryCell(currentLevel, targetLevel, targetMap);

        sourceMap.setPlayer(null);
        player.setActorToNextCell(entryCell);
        targetMap.setPlayer(player);

        map = targetMap;
        currentLevel = targetLevel;
    }

    private void validateLevelChange(int targetLevel) {
        if (targetLevel < 1 || targetLevel > 3) {
            throw new IllegalArgumentException("The level must be between 1 and 3.");
        }

        if (Math.abs(targetLevel - currentLevel) != 1) {
            throw new IllegalArgumentException("Only adjacent levels can be entered.");
        }
    }

    private Cell getEntryCell(int sourceLevel, int targetLevel, GameMap targetMap) {
        if (sourceLevel == 1 && targetLevel == 2) {
            return targetMap.getCell(1, 5);
        }
        if (sourceLevel == 2 && targetLevel == 1) {
            return targetMap.getCell(10, 1);
        }
        if (sourceLevel == 2 && targetLevel == 3) {
            return targetMap.getCell(1, 1);
        }
        if (sourceLevel == 3 && targetLevel == 2) {
            return targetMap.getCell(10, 5);
        }

        throw new IllegalArgumentException("There is no entrance for this level change.");
    }

    public void setPlayerPosition(int x, int y) {
        playerPosition.put("X", x);
        playerPosition.put("Y", y);
    }

    public Map<String, Integer> getPlayerPosition() {
        return this.playerPosition;
    }

    public Actor[] getNeighbourActors() {
        Actor[] result = new Actor[4];
        Cell playerCell = map.getCell(playerPosition.get("X"), playerPosition.get("Y"));

        try {
        if (playerCell.getNeighbor(0, -1).getActor() != null)
            result[0] = playerCell.getNeighbor(0, -1).getActor(); // Upward neighbour
        if (playerCell.getNeighbor(0, 1).getActor() != null)
            result[1] = playerCell.getNeighbor(0, 1).getActor(); // Downward neighbour
        if (playerCell.getNeighbor(-1, 0).getActor() != null)
            result[2] = playerCell.getNeighbor(-1, 0).getActor(); // Leftward neighbour
        if (playerCell.getNeighbor(1, 0).getActor() != null)
            result[3] = playerCell.getNeighbor(1, 0).getActor(); // Rightward neighbour
        } catch (NullPointerException ignored) { }

        return result;
    }
}
