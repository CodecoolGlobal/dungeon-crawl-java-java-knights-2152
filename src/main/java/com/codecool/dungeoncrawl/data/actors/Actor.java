package com.codecool.dungeoncrawl.data.actors;

import com.codecool.dungeoncrawl.data.Cell;
import com.codecool.dungeoncrawl.data.Drawable;

public abstract class Actor implements Drawable {
    protected Cell cell;
    private int health;
    private int damage;

    public Actor(Cell cell, int health, int damage) {
        this.cell = cell;
        this.cell.setActor(this);
        this.health = health;
        this.damage = damage;
    }

    public void move(int dx, int dy) {
        if (isNeighborCellInvalid(dx, dy)) {
            return;
        }

        Cell nextCell = cell.getNeighbor(dx, dy);
        cell.setActor(null);
        nextCell.setActor(this);
        cell = nextCell;
    }

    public boolean isNeighborCellInvalid(int dx, int dy) {
        String tileName = cell.getNeighbor(dx, dy).getType().getTileName();
        boolean isWalkable = tileName.equals("floor")
                || tileName.equals("load")
                || tileName.equals("save");

        return !isWalkable || cell.getNeighbor(dx, dy).getActor() != null;
    }

    protected void setActorToNextCell(Cell nextCell) {
        cell.setActor(null);
        nextCell.setActor(this);
        cell = nextCell;
    }

    public void setHealth(int health) {
        this.health = health;
    }

    public int getHealth() {
        return health;
    }

    public void setDamage(int damage) {
        this.damage = damage;
    }

    public int getDamage() {
        return damage;
    }

    public Cell getCell() {
        return cell;
    }

    public int getX() {
        return cell.getX();
    }

    public int getY() {
        return cell.getY();
    }

    public abstract void attack(Cell nextCell);
    public abstract String toString();
}
