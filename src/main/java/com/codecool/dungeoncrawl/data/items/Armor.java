package com.codecool.dungeoncrawl.data.items;

import com.codecool.dungeoncrawl.data.Cell;

public class Armor extends Item {

    private int defenseValue;

    public Armor(Cell cell) {
        super(cell);
        this.itemType = ItemType.ARMOR;
        this.defenseValue = 3;
        this.itemName = "Armor";
    }

    @Override
    public String getTileName() {
        return "armor";
    }

    public int getDefenseValue() {
        return defenseValue;
    }

    @Override
    public int getAbility() {
        return getDefenseValue();
    }
}
