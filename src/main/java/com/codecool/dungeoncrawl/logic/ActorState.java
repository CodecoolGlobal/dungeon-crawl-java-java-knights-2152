package com.codecool.dungeoncrawl.logic;

import com.codecool.dungeoncrawl.data.actors.NpcType;

public record ActorState(
        String type,
        NpcType behavior,
        int health,
        int damage,
        boolean following
) {}
