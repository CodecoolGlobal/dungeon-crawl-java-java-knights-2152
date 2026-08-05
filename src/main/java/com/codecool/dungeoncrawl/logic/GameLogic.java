package com.codecool.dungeoncrawl.logic;

import com.codecool.dungeoncrawl.data.Cell;
import com.codecool.dungeoncrawl.data.CellType;
import com.codecool.dungeoncrawl.data.GameMap;
import com.codecool.dungeoncrawl.data.actors.Actor;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class GameLogic {
    private GameMap map;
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
            databaseManager.save(map);
        } else if (currentCell.getType() == CellType.LOAD || map.getPlayer().getHealth() <= 0) {
            loadSafeGame();
        }
    }

    public void loadSafeGame() {
        GameMap loadedMap = databaseManager.load();
        if (loadedMap != null) {
            this.map = loadedMap;
        }
    }

    public int getPlayerDamage() {
        return map.getPlayer().getDamage();
    }

    public int getCurrentLevel() {
        return currentLevel;
    }

    public void setCurrentLevel(int level) {
        try {
            this.map = MapLoader.loadMap(level);
            this.currentLevel = level;
        } catch (RuntimeException ignored) {

        }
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
