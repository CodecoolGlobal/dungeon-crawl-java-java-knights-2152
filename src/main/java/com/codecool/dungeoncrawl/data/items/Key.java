package com.codecool.dungeoncrawl.data.items;

import com.codecool.dungeoncrawl.data.Cell;

public class Key extends Item {

    public Key(Cell cell) {
        super(cell);
        this.itemType = ItemType.KEY;
        this.itemName = "Key";
    }

    @Override
    public int getAbility() {
        return 0;
    }

    @Override
    public String getTileName() {
        return "key";
    }
}
