package com.codecool.dungeoncrawl.logic;

import com.codecool.dungeoncrawl.data.Cell;
import com.codecool.dungeoncrawl.data.CellType;
import com.codecool.dungeoncrawl.data.GameMap;

public class GameLogic {
    private GameMap map;
    private final GameDatabaseManager databaseManager = new GameDatabaseManager();

    public GameLogic() {
        this.map = MapLoader.loadMap();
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

    public String getPlayerHealth() {
        return Integer.toString(map.getPlayer().getHealth());
    }

    public String getPlayerInventory() {
        return map.getPlayer().getItemsName();
    }


    public GameMap getMap() {
        return map;
    }

    public void checkSaveOrLoad(){
        Cell currentCell = map.getPlayer().getCell();

        if (currentCell.getType() == CellType.SAVE) {
            databaseManager.save(map);
        } else if (currentCell.getType() == CellType.LOAD) {
            GameMap loadedMap = databaseManager.load();
            if (loadedMap != null) {
                this.map = loadedMap;
            }
        }

    }


    public String getPlayerDamage() {
        return Integer.toString(map.getPlayer().getDamage());
    }
}
