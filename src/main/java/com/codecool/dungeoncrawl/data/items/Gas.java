package com.codecool.dungeoncrawl.data.items;

import com.codecool.dungeoncrawl.data.Cell;

public class Gas extends Item {

    public Gas(Cell cell) {
        super(cell);
        this.itemType = ItemType.GAS;
        this.itemName = "Gas";
    }

    @Override
    public int getAbility() {
        return 0;
    }

    @Override
    public String getTileName() {
        return "gas";
    }

}
