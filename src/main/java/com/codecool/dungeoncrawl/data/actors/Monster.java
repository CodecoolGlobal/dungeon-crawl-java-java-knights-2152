package com.codecool.dungeoncrawl.data.actors;

import com.codecool.dungeoncrawl.data.Cell;

public abstract class Monster extends Actor {

    private final MonsterType behavior;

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
        Actor attackedTarget = nextCell.getActor() instanceof Player ? nextCell.getActor() : null;

        if (attackedTarget != null) {
            // Player health lecsökken a Monster damage számával
            int playerNewHealth = attackedTarget.getHealth() - getDamage();
            attackedTarget.setHealth(playerNewHealth);

            // Monster is megsebződik a Player damage számának 80%-val
            if (nextCell.getActor() instanceof Player) {
                if (playerNewHealth > 0) {
                    setHealth((int) (getHealth() - ((nextCell.getActor()).getDamage() * 0.2)));
                }
            }
        }
    }
}
