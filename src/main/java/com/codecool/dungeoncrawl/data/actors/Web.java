package com.codecool.dungeoncrawl.data.actors;

import com.codecool.dungeoncrawl.data.Cell;

public class Web extends Monster {

    public Web(Cell cell, MonsterType behavior, int health, int damage) {
        super(cell, behavior, health, damage);
    }

    @Override
    public String toString() {
        return "TURTLE";
    }

    @Override
    public void attack(Cell nextCell) {
    }

    @Override
    public String getTileName() {
        return "web";
    }
}
