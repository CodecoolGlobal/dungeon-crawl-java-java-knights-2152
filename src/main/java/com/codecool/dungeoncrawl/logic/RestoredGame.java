package com.codecool.dungeoncrawl.logic;

import com.codecool.dungeoncrawl.data.GameMap;

import java.util.Map;

public record RestoredGame(
        int currentLevel,
        Map<Integer, GameMap> maps
) {}
