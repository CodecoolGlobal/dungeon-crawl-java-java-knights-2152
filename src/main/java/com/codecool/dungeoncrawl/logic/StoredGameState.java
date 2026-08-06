package com.codecool.dungeoncrawl.logic;

public record StoredGameState(
        int version,
        GameState gameState
) {}
