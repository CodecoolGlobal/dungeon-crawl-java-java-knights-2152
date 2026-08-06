package com.codecool.dungeoncrawl.logic;

import com.codecool.dungeoncrawl.data.Cell;
import com.codecool.dungeoncrawl.data.CellType;
import com.codecool.dungeoncrawl.data.GameMap;
import com.codecool.dungeoncrawl.data.TerrainObjects.Arrow;
import com.codecool.dungeoncrawl.data.TerrainObjects.TerrainObject;
import com.codecool.dungeoncrawl.data.TerrainObjects.TerrainType;
import com.codecool.dungeoncrawl.data.actors.Actor;
import com.codecool.dungeoncrawl.data.actors.Dobby;
import com.codecool.dungeoncrawl.data.actors.FinalBoss;
import com.codecool.dungeoncrawl.data.actors.Ghost;
import com.codecool.dungeoncrawl.data.actors.Npc;
import com.codecool.dungeoncrawl.data.actors.Player;
import com.codecool.dungeoncrawl.data.actors.Skeleton;
import com.codecool.dungeoncrawl.data.actors.Villager;
import com.codecool.dungeoncrawl.data.actors.Web;
import com.codecool.dungeoncrawl.data.items.Armor;
import com.codecool.dungeoncrawl.data.items.BaseballBat;
import com.codecool.dungeoncrawl.data.items.Cheese;
import com.codecool.dungeoncrawl.data.items.Gas;
import com.codecool.dungeoncrawl.data.items.HealthPotion;
import com.codecool.dungeoncrawl.data.items.Item;
import com.codecool.dungeoncrawl.data.items.Key;
import com.codecool.dungeoncrawl.data.items.Sword;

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

    public static RestoredGame fromGameState(GameState state) {
        Map<Integer, GameMap> maps = new HashMap<>();

        for (Map.Entry<Integer, MapState> entry : state.mapStates().entrySet()) {
            GameMap map = fromMapState(entry.getValue());
            maps.put(entry.getKey(), map);
        }

        GameMap currentMap = maps.get(state.currentLevel());
        if (currentMap == null) {
            throw new IllegalArgumentException("Saved current level is missing.");
        }
        restorePlayer(currentMap, state.playerState());

        return new RestoredGame(state.currentLevel(), maps);
    }

    private static GameMap fromMapState(MapState state) {
        GameMap map = new GameMap(state.width(), state.height(), CellType.EMPTY);

        for (CellState savedCell : state.cells()) {
            Cell cell = map.getCell(savedCell.x(), savedCell.y());
            if (cell == null) {
                throw new IllegalArgumentException("Invalid cell coordinates in save.");
            }

            cell.setType(savedCell.cellType());
            if (savedCell.terrain() != null) {
                createTerrain(savedCell.terrain(), cell);
            }
            if (savedCell.item() != null) {
                createItem(savedCell.item().type(), cell);
            }
            if (savedCell.actor() != null) {
                createActor(savedCell.actor(), cell);
            }
        }
        return map;
    }

    private static void restorePlayer(GameMap map, PlayerState state) {
        Cell cell = map.getCell(state.x(), state.y());
        if (cell == null || cell.getActor() != null) {
            throw new IllegalArgumentException("Invalid player position in save.");
        }

        Player player = new Player(cell);
        for (String itemType : state.inventory()) {
            player.addItem(createItem(itemType, cell));
        }
        cell.setItem(null);
        player.restoreState(state.health(), state.damage());
        map.setPlayer(player);
    }

    private static Actor createActor(ActorState state, Cell cell) {
        Npc actor = switch (state.type()) {
            case "Skeleton" -> new Skeleton(cell, state.behavior(), state.health(), state.damage());
            case "Web" -> new Web(cell, state.behavior(), state.health(), state.damage());
            case "Ghost" -> new Ghost(cell, state.behavior(), state.health(), state.damage());
            case "Dobby" -> new Dobby(cell, state.behavior(), state.health(), state.damage());
            case "Villager" -> new Villager(cell, state.behavior(), state.health(), state.damage());
            case "FinalBoss" -> new FinalBoss(cell, state.behavior(), state.health(), state.damage());
            default -> throw new IllegalArgumentException("Unknown actor type: " + state.type());
        };

        if (actor instanceof Dobby && state.following()) {
            ((Dobby) actor).follow();
        }
        return actor;
    }

    private static Item createItem(String type, Cell cell) {
        return switch (type) {
            case "Sword" -> new Sword(cell);
            case "Armor" -> new Armor(cell);
            case "Baseball bat" -> new BaseballBat(cell);
            case "Key" -> new Key(cell);
            case "Health potion" -> new HealthPotion(cell);
            case "Cheese" -> new Cheese(cell);
            case "Gas" -> new Gas(cell);
            default -> throw new IllegalArgumentException("Unknown item type: " + type);
        };
    }

    private static void createTerrain(TerrainType type, Cell cell) {
        if (type == TerrainType.UP || type == TerrainType.DOWN
                || type == TerrainType.LEFT || type == TerrainType.RIGHT) {
            int direction = switch (type) {
                case UP, LEFT -> -1;
                case DOWN, RIGHT -> 1;
                default -> 0;
            };
            new Arrow(cell, type, direction);
        } else {
            new TerrainObject(cell, type);
        }
    }


    private static CellState toCellState(Cell cell) {
        Actor actor = cell.getActor();
        boolean hasNonPlayerActor = actor != null && !(actor instanceof Player);
        ActorState actorState = null;
        if (hasNonPlayerActor) {
            Npc npc = (Npc) actor;
            actorState = new ActorState(
                    actor.getClass().getSimpleName(),
                    npc.getBehavior(),
                    actor.getHealth(),
                    actor.getDamage(),
                    actor instanceof Dobby && ((Dobby) actor).isFollowing());
        }

        return new CellState(
                cell.getX(),
                cell.getY(),
                cell.getType(),
                actorState,
                cell.getItem() != null ? new ItemState(cell.getItem().getItemName()) : null,
                cell.getTerrainObject() != null ? cell.getTerrainObject().getType() : null
        );
    }
}
