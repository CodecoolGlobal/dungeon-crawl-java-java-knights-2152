package com.codecool.dungeoncrawl.data.items;

import com.codecool.dungeoncrawl.data.Cell;
import com.codecool.dungeoncrawl.data.actors.Actor;
import com.codecool.dungeoncrawl.data.actors.FinalBoss;
import com.codecool.dungeoncrawl.data.actors.Npc;
import com.codecool.dungeoncrawl.data.actors.Player;

public class Cheese extends Item {

    public Cheese(Cell cell) {
        super(cell);
        this.itemType = ItemType.WEAPON;
        this.itemName = "Cheese";
    }

    @Override
    public String getTileName() {
        return "cheese";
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
                Actor targetActor = targetCell.getActor();
                targetCell.setItem(new Gas(targetCell));
                if (targetActor instanceof Npc) {
                    targetActor.setHealth(targetActor.getHealth() - 50);
                    if (targetActor.getHealth() <= 0) {
                        if (targetActor instanceof FinalBoss) player.killFinalBoss();
                        targetCell.setActor(null);
                    }
                }
            }
        }
        player.removeItem(this);
    }
}
