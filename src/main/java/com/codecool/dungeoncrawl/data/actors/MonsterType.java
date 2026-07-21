package com.codecool.dungeoncrawl.data.actors;

public enum MonsterType {

    PEACEFUL("Avoids combat. "),
    AGGRESSIVE("Attacks on sight. "),
    DEFENSIVE("Attacks when threatened. ");

    private final String description;

    MonsterType(String description) {
        this.description = description;
    }

    public String getDescription() {
        return description;
    }

}

