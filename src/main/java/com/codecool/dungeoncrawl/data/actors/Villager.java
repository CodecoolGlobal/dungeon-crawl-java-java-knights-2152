package com.codecool.dungeoncrawl.data.actors;

import com.codecool.dungeoncrawl.data.Cell;

public class Villager extends Npc {

    public Villager(Cell cell, NpcType behavior, int health, int damage) {
        super(cell, behavior, health, damage);
    }

    @Override
    public String toString() {return "VILLAGER";}

    @Override
    public void attack(Cell nextcell) {
    }

    @Override
    public String getTileName() {
        return "villager";
    }

    public String talk() {
        return "Welcome traveler! ";
    }
}
