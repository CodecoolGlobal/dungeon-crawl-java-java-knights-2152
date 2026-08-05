package com.codecool.dungeoncrawl.logic;

import com.codecool.dungeoncrawl.data.CellType;

public record CellState(
        int x,
        int y,
        CellType cellType,
        String actorType,
        Integer actorHealth,
        Integer actorDamage,
        String itemType,
        String terrainType
) {
}