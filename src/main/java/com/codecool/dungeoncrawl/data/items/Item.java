package com.codecool.dungeoncrawl.data.items;

import com.codecool.dungeoncrawl.data.Cell;
import com.codecool.dungeoncrawl.data.Drawable;

public abstract class Item implements Drawable {

    protected Ability ability;
    private Cell cell;
    String itemName;

    public Item(Cell cell) {
        this.cell = cell;
        this.cell.setItem(this);
    }

    public Ability getAbility() {
        return ability;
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

    public String  getItemName() {
        return itemName;
    }
}
