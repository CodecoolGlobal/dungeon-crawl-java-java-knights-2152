package com.codecool.dungeoncrawl.logic;

import com.codecool.dungeoncrawl.data.CellType;
import com.codecool.dungeoncrawl.data.TerrainObjects.TerrainType;

public record CellState(
        int x,
        int y,
        CellType cellType,
        ActorState actor,
        ItemState item,
        TerrainType terrain
) {}