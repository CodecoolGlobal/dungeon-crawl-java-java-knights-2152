package com.codecool.dungeoncrawl.data.TerrainObjects;

import com.codecool.dungeoncrawl.data.Cell;
import com.codecool.dungeoncrawl.data.Drawable;

public class TerrainObject implements Drawable {

    private Cell cell;
    private TerrainType type;

    public TerrainObject(Cell cell, TerrainType type) {
        this.cell = cell;
        this.type = type;

        cell.setTerrainObject(this);
    }


    /*public TerrainType getType() {
        return type;
    }

    public int getX() {
        return cell.getX();
    }


    public int getY() {
        return cell.getY();
    }*/

    public Cell getCell() {
        return cell;
    }

    @Override
    public String getTileName() {
        return type.getTileName();
    }
}
