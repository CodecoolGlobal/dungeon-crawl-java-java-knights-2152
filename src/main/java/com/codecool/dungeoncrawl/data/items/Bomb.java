package com.codecool.dungeoncrawl.data.items;

import com.codecool.dungeoncrawl.data.Cell;

public class Bomb extends Item {

    private int damage;

    public Bomb(Cell cell) {
        super(cell);
        this.itemType = ItemType.EXTRA;
        this.damage = 10;
        this.itemName = "Bomb";
    }

    @Override
    public String getTileName() {
        return "bomb";
    }

    public int getDamage() {
        return damage;
    }

    @Override
    public int getAbility() {
        return damage;
    }
}
