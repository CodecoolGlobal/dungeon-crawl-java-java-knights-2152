package com.codecool.dungeoncrawl.data.actors;

import com.codecool.dungeoncrawl.data.Cell;

public class Ghost extends Npc {

    public Ghost(Cell cell, NpcType behavior, int health, int damage) {
        super(cell, behavior, health, damage);
    }

    @Override
    public String toString() {
        return "GHOST";
    }

    @Override
    public String getTileName() {
        return "ghost";
    }
}

