package com.codecool.dungeoncrawl.data;

import com.codecool.dungeoncrawl.data.TerrainObjects.TerrainObject;
import com.codecool.dungeoncrawl.data.actors.Actor;
import com.codecool.dungeoncrawl.data.items.Item;

import java.util.HashMap;
import java.util.Map;

public class Cell implements Drawable {
    private CellType type;
    private Actor actor;
    private Item item;
    private TerrainObject terrainObject;
    private GameMap gameMap;
    private Map<String, Integer> coords;

    public Cell(GameMap gameMap, int x, int y, CellType type) {
        this.gameMap = gameMap;
        this.coords = new HashMap<>();
        this.coords.put("X", x);
        this.coords.put("Y", y);
        this.type = type;
    }

    public CellType getType() {
        return type;
    }

    public void setType(CellType type) {
        this.type = type;
    }

    public void setActor(Actor actor) {
        this.actor = actor;
    }

    public void setItem(Item item) {
        this.item = item;
    }

    public Actor getActor() {
        return actor;
    }

    public Item getItem() { return item; }

    public Cell getNeighbor(int dx, int dy) {
        return gameMap.getCell(getX() + dx, getY() + dy);
    }

    @Override
    public String getTileName() {
        return type.getTileName();
    }

    public int getX() {
        return coords.get("X");
    }

    public int getY() {
        return coords.get("Y");
    }

    public void setTerrainObject(TerrainObject terrainObject) {
        this.terrainObject = terrainObject;
    }

    public TerrainObject getTerrainObject() {
        return terrainObject;
    }

    public GameMap getGameMap() {
        return gameMap;
    }
}
