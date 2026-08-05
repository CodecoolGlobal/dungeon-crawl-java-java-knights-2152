package com.codecool.dungeoncrawl.logic;

import java.util.Map;

public record GameState(
        int currentLevel,
        PlayerState playerState,
        Map<Integer, MapState> mapStates
) {
    public GameState {
        if (currentLevel < 1 || currentLevel > 3) {
            throw new IllegalArgumentException(
                    "The level must be between 1 and 3."
            );
        }

        mapStates = Map.copyOf(mapStates);
    }
}