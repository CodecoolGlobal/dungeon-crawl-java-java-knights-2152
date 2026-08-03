package com.codecool.dungeoncrawl.logic;

import com.codecool.dungeoncrawl.data.Cell;
import com.codecool.dungeoncrawl.data.CellType;
import com.codecool.dungeoncrawl.data.GameMap;
import com.codecool.dungeoncrawl.data.TerrainObjects.Arrow;

public class GameLogic {
    private GameMap map;
    private final GameDatabaseManager databaseManager = new GameDatabaseManager();
    private int currentLevel;

    public GameLogic() {
        setCurrentLevel(1);
        databaseManager.createTableIfNotExists();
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
}
