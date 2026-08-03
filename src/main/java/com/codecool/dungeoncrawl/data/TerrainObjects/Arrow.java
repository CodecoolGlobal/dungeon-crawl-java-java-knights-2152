package com.codecool.dungeoncrawl.data.TerrainObjects;

import com.codecool.dungeoncrawl.data.Cell;

public class Arrow extends TerrainObject {
    private final int direction;

    public Arrow(Cell cell, TerrainType type, int direction) {
        super(cell, type);
        this.direction = direction;
    }

    public int getDirection() {
        return direction;
    }
}
