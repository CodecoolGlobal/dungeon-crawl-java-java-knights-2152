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
        return "\"Welcome, traveler! We need your help. Dobby has been captured by a fearsome monster and is being held in its lair. Rescue him before it's too late!\n" +
                "\n" +
                "Oh, and one more thing... Your mother asked me to remind you not to eat any cheese. You're lactose intolerant, but it's your choice. Take the risk if you want... just don't come near me afterwards!.\n" +
                "\n" +
                "Good luck!\"\n ";
    }
}
