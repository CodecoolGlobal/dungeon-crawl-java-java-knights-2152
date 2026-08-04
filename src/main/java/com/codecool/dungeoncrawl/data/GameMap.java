package com.codecool.dungeoncrawl.data;

import com.codecool.dungeoncrawl.data.actors.Npc;
import com.codecool.dungeoncrawl.data.actors.Player;

import java.util.HashSet;
import java.util.Set;

public class GameMap {
    private int width;
    private int height;
    private Cell[][] cells;
    public Set<Npc> aggressiveNpcPositions;

    private Player player;

    public GameMap(int width, int height, CellType defaultCellType) {
        this.width = width;
        this.height = height;
        cells = new Cell[width][height];
        for (int x = 0; x < width; x++) {
            for (int y = 0; y < height; y++) {
                cells[x][y] = new Cell(this, x, y, defaultCellType);
            }
        }
        this.aggressiveNpcPositions = new HashSet<>();
    }

    public Cell getCell(int x, int y) {
        Cell result = cells[0][0];
        try {
            result = cells[x][y];
        } catch (IndexOutOfBoundsException ignored) { }

        return result;
    }

    public void setPlayer(Player player) {
        this.player = player;
    }

    public Player getPlayer() {
        return player;
    }

    public int getWidth() {
        return width;
    }

    public int getHeight() {
        return height;
    }

    public void updateAggressiveMonsterPositions() {
        for (Npc npc : aggressiveNpcPositions.stream().toList()) {
            if (npc.getCell().getActor() == null) {
                aggressiveNpcPositions.remove(npc);
                break;
            }
            int randomDx = (int) (Math.random() * 3) - 1; // -1, 0, or 1
            int randomDy = (int) (Math.random() * 3) - 1; // -1, 0, or 1
            npc.move(randomDx, randomDy);
        }
    }

}
