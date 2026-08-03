package com.codecool.dungeoncrawl.data.actors;

import com.codecool.dungeoncrawl.data.Cell;

public class Skeleton extends Npc {

    public Skeleton(Cell cell, NpcType behavior, int health, int damage) {
        super(cell, behavior, health, damage);
    }

    @Override
    public String toString() {
        return "SKELETON";
    }

    @Override
    public String getTileName() {
        return "skeleton";
    }
}
