package com.codecool.dungeoncrawl.data.actors;

import com.codecool.dungeoncrawl.data.Cell;

public abstract class Monster extends Actor {

    protected MonsterType behavior;
    protected int health;
    protected int damage;

    public Monster(Cell cell, MonsterType behavior, int health, int damage) {
        super(cell, health);
        this.behavior = behavior;
        this.damage = damage;
    }

    public MonsterType getBehavior() {
        return behavior;
    }

    public int getHealth() {
        return health;
    }

    public int getDamage() {
        return damage;
    }

    @Override
    public void attack(Cell nextCell) {

    }
}
