package com.codecool.dungeoncrawl.data.actors;

import com.codecool.dungeoncrawl.data.Cell;

public class FinalBoss extends Npc {

    public FinalBoss(Cell cell, NpcType behavior, int health, int damage) {
        super(cell, behavior, health, damage);
    }

    @Override
    public String toString() {
        return "FINALBOSS";
    }

    @Override
    public String getTileName() {
        return "finalBoss";
    }
}
