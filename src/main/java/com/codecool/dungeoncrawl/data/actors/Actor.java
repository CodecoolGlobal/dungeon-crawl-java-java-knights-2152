package com.codecool.dungeoncrawl.data.actors;

import com.codecool.dungeoncrawl.data.Cell;
import com.codecool.dungeoncrawl.data.Drawable;

public abstract class Actor implements Drawable {
    protected Cell cell;
    private int health;

    public Actor(Cell cell, int health) {
        this.cell = cell;
        this.cell.setActor(this);
        this.health = health;
    }

    public void move(int dx, int dy) {
        if (!cell.getNeighbor(dx, dy).getType().getTileName().equals("floor")
                || cell.getNeighbor(dx, dy).getActor() != null) {
            return;
        }
        Cell nextCell = cell.getNeighbor(dx, dy);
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
}
