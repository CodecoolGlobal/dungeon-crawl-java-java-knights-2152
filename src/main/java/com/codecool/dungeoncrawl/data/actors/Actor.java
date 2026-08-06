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

    public boolean move(int dx, int dy) {
        Cell nextCell = cell.getNeighbor(dx, dy);
        if (nextCell == null) return false;

        if (nextCell.getActor() != null) {
            attack(nextCell);
        }

        if (isNeighbourCellInvalid(dx, dy)) {
            return false;
        }

        setActorToNextCell(nextCell);
        return true;
    }

    public boolean isNeighbourCellInvalid(int dx, int dy) {
        Cell nextCell = cell.getNeighbor(dx, dy);
        if (nextCell == null) return true;
        String tileName = nextCell.getType().getTileName();
        boolean isWalkable = tileName.equals("floor")
                || tileName.equals("load")
                || tileName.equals("save");

        return !isWalkable || (nextCell.getActor() != null && !(nextCell.getActor() instanceof Dobby));
    }

    protected void setActorToNextCell(Cell targetCell) {
        cell.setActor(null);
        targetCell.setActor(this);
        cell = targetCell;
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

    public String talk() {
        return null;
    }

    private boolean isTargetCellValid(int dx, int dy) {
        boolean validX = cell.getX() + dx < cell.getGameMap().getWidth();
        boolean validY = cell.getY() + dy < cell.getGameMap().getHeight();
        return validX && validY;
    }
}
