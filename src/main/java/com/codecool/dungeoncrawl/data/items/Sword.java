package com.codecool.dungeoncrawl.data.items;

import com.codecool.dungeoncrawl.data.Cell;

public class Sword extends Item {

    private int damage;

    public Sword(Cell cell) {
        super(cell);
        this.itemType = ItemType.WEAPON;
        this.damage = 5;
        this.itemName = "Sword";
    }

    @Override
    public String getTileName() {
        return "sword";
    }

    public int getDamage() {
        return damage;
    }

    @Override
    public int getAbility() {
        return damage;
    }
}
