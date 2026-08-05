package com.codecool.dungeoncrawl.data.actors;

public enum NpcType {
    FINALBOSS("You need to kill him. "),
    COMMUNICATIVE("Talks to you when triggered. "),
    FRIENDLY("Follows and helps you. "),
    PEACEFUL("Avoids combat. "),
    AGGRESSIVE("Attacks on sight. "),
    DEFENSIVE("Attacks when threatened. ");

    private final String description;

    NpcType(String description) {
        this.description = description;
    }

    public String getDescription() {
        return description;
    }

}

