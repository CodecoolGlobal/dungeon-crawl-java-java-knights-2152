package com.codecool.dungeoncrawl.data.items;

import com.codecool.dungeoncrawl.data.Cell;
import com.codecool.dungeoncrawl.data.actors.Npc;
import com.codecool.dungeoncrawl.data.actors.Player;

public class Grenade extends Item {

    public Grenade(Cell cell) {
        super(cell);
        this.itemType = ItemType.WEAPON;
        this.itemName = "Grenade";
    }

    @Override
    public String getTileName() {
        return "grenade";
    }

    @Override
    public int getAbility() {
        return 0;
    }

    public void use(Player player) {
        Cell playerCell = player.getCell();

        for (int dx = -1; dx <= 1; dx++) {
            for (int dy = -1; dy <= 1; dy++) {

                if (dx == 0 && dy == 0) {
                    continue;
                }

                Cell targetCell = playerCell.getNeighbor(dx, dy);
                targetCell.setItem(new Gas(targetCell));

                if (targetCell.getActor() instanceof Npc) {
                    targetCell.getActor().setHealth(0);
                    targetCell.setActor(null);

                }
            }
        }
        player.removeItem(this);
    }
}
