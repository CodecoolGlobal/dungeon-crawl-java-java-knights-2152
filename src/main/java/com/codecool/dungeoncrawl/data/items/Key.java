package com.codecool.dungeoncrawl.data.items;

import com.codecool.dungeoncrawl.data.Cell;
import com.codecool.dungeoncrawl.data.actors.Player;

public class Key extends Item {

    public Key(Cell cell) {
        super(cell);
        this.itemType = ItemType.KEY;
        this.itemName = "Key";
    }

    public void use(Player player) {
        Cell playerCell = player.getCell();

        player.removeItem(this);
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
