package com.codecool.dungeoncrawl.data.actors;

import com.codecool.dungeoncrawl.data.Cell;

public class Turtle extends Monster {

    public Turtle(Cell cell, MonsterType behavior, int health, int damage) {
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
        return "turtle";
    }
}
