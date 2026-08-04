package com.codecool.dungeoncrawl.data.actors;

import com.codecool.dungeoncrawl.data.Cell;

public class Web extends Npc {

    public Web(Cell cell, NpcType behavior, int health, int damage) {
        super(cell, behavior, health, damage);
    }

    @Override
    public String toString() {
        return "WEB";
    }

    @Override
    public void attack(Cell nextCell) {
    }

    @Override
    public String getTileName() {
        return "web";
    }

    public String talk() {
        return "Welcome traveler!";
    }
}
