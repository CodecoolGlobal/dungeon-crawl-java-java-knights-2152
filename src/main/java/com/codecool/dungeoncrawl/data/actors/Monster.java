package com.codecool.dungeoncrawl.data.actors;

import com.codecool.dungeoncrawl.data.Cell;

public abstract class Monster extends Actor {

    protected MonsterType behavior;

    public Monster(Cell cell, MonsterType behavior, int health, int damage) {
        super(cell, health, damage);
        this.behavior = behavior;
    }

    @Override
    public String toString() {
        return "MONSTER";
    }

    public MonsterType getBehavior() {
        return behavior;
    }

    @Override
    public void attack(Cell nextCell) {

    }
}
