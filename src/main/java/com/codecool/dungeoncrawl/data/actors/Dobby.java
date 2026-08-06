package com.codecool.dungeoncrawl.data.actors;

import com.codecool.dungeoncrawl.data.Cell;

public class Dobby extends Npc {

    private boolean following = false;

    public Dobby(Cell cell, NpcType behavior, int health, int damage) {
        super(cell, behavior, health, damage);
    }

    public void follow() {
        following = true;
    }

    public boolean isFollowing() {
        return following;
    }

    @Override
    public String getTileName() {
        return "dobby";
    }

    @Override
    public String toString() {
        return "DOBBY";
    }

    @Override
    public String talk() {
        return "Dobby is following its Savior!";
    }
}
