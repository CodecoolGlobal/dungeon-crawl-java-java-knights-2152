package com.codecool.dungeoncrawl.logic;

import com.codecool.dungeoncrawl.data.Cell;
import com.codecool.dungeoncrawl.data.GameMap;
import com.codecool.dungeoncrawl.data.actors.Actor;
import com.codecool.dungeoncrawl.data.actors.Player;
import com.codecool.dungeoncrawl.data.items.Item;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class GameStateMapper {

    private GameStateMapper() {
    }

    public static PlayerState toPlayerState(Player player) {
        List<String> inventory = player.getInventory()
                .stream()
                .map(Item::getItemName)
                .toList();

        return new PlayerState(
                player.getX(),
                player.getY(),
                player.getHealth(),
                player.getDamage(),
                inventory);
    }

    public static MapState toMapState(GameMap map) {
        List<CellState> cells = new ArrayList<>();

        for (int y = 0; y < map.getHeight(); y++) {
            for (int x = 0; x < map.getWidth(); x++) {
                cells.add(toCellState(map.getCell(x, y)));
            }
        }

        return new MapState(
                map.getWidth(),
                map.getHeight(),
                cells
        );
    }

    public static GameState toGameState(
            int currentLevel,
            Map<Integer, GameMap> maps
    ) {
        GameMap currentMap = maps.get(currentLevel);

        if (currentMap == null || currentMap.getPlayer() == null) {
            throw new IllegalArgumentException(
                    "The current map or player could not be found."
            );
        }

        Map<Integer, MapState> mapStates = new HashMap<>();

        for (Map.Entry<Integer, GameMap> entry : maps.entrySet()) {
            mapStates.put(
                    entry.getKey(),
                    toMapState(entry.getValue())
            );
        }

        return new GameState(
                currentLevel,
                toPlayerState(currentMap.getPlayer()),
                mapStates
        );
    }

    private static CellState toCellState(Cell cell) {
        Actor actor = cell.getActor();
        boolean hasNonPlayerActor = actor != null && !(actor instanceof Player);

        return new CellState(
                cell.getX(),
                cell.getY(),
                cell.getType(),
                hasNonPlayerActor ? actor.getClass().getSimpleName() : null,
                hasNonPlayerActor ? actor.getHealth() : null,
                hasNonPlayerActor ? actor.getDamage() : null,
                cell.getItem() != null
                        ? cell.getItem().getClass().getSimpleName()
                        : null,
                cell.getTerrainObject() != null
                        ? cell.getTerrainObject().getType().name()
                        : null
        );
    }
}
