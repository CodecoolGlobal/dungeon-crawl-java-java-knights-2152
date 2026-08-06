package com.codecool.dungeoncrawl.logic;

import java.util.List;

public record PlayerState(
        int x,
        int y,
        int health,
        int damage,
        List<String> inventory
) {
    public PlayerState {
        inventory = List.copyOf(inventory);
    }
}
