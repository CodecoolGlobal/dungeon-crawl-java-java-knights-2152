package com.codecool.dungeoncrawl.logic;

import java.util.List;

public record MapState(
        int width,
        int height,
        List<CellState> cells
) {
    public MapState {
        cells = List.copyOf(cells);
    }
}