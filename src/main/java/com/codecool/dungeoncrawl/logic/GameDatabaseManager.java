package com.codecool.dungeoncrawl.logic;

import com.codecool.dungeoncrawl.data.Cell;
import com.codecool.dungeoncrawl.data.GameMap;
import com.codecool.dungeoncrawl.data.actors.Player;
import com.codecool.dungeoncrawl.data.actors.*;
import com.codecool.dungeoncrawl.data.items.*;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class GameDatabaseManager {

    private static final String DB_URL = "jdbc:h2:./game_db";

    private static final String SAVE_SQL =
            "MERGE INTO game_state (id, map_data, player_x, player_y, player_health, inventory) " +
                    "VALUES (1, ?, ?, ?, ?, ?)";

    public void createTableIfNotExists() {
        try (Connection connection = DriverManager.getConnection(DB_URL);
             Statement statement = connection.createStatement()) {

            statement.execute(
                    "CREATE TABLE IF NOT EXISTS game_state (" +
                            "id INTEGER PRIMARY KEY, " +
                            "map_data TEXT NOT NULL, " +
                            "player_x INTEGER NOT NULL, " +
                            "player_y INTEGER NOT NULL, " +
                            "player_health INTEGER NOT NULL, " +
                            "inventory TEXT NOT NULL)"
            );

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void save(GameMap map) {
        try (Connection connection = DriverManager.getConnection(DB_URL);
             PreparedStatement statement = connection.prepareStatement(SAVE_SQL)) {

            Cell playerCell = map.getPlayer().getCell();

            statement.setString(1, serializeMap(map));
            statement.setInt(2, playerCell.getX());
            statement.setInt(3, playerCell.getY());
            statement.setInt(4, map.getPlayer().getHealth());
            statement.setString(5, map.getPlayer().getItemsName());

            statement.executeUpdate();
            System.out.println("Játék elmentve.");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public GameMap load() {
        try (Connection connection = DriverManager.getConnection(DB_URL);
             Statement statement = connection.createStatement();
             ResultSet resultSet = statement.executeQuery(
                     "SELECT * FROM game_state WHERE id = 1")) {

            if (!resultSet.next()) {
                System.out.println("Nincs mentett játékállás.");
                return null;
            }

            String mapData = resultSet.getString("map_data");
            int playerX = resultSet.getInt("player_x");
            int playerY = resultSet.getInt("player_y");
            int playerHealth = resultSet.getInt("player_health");
            String inventoryData = resultSet.getString("inventory");

            GameMap map = MapLoader.loadMap(mapData);

            Player player = new Player(map.getCell(playerX, playerY));
            player.setHealth(playerHealth);
            map.setPlayer(player);

            if (inventoryData != null && !inventoryData.isEmpty()) {
                String[] itemNames = inventoryData.split(", ");
                for (String itemName : itemNames) {
                    Item item = createItem(itemName, player.getCell());
                    player.addItem(item);
                }
            }

            System.out.println("Játék betöltve.");
            return map;

        } catch (SQLException e) {
            e.printStackTrace();
            return null;
        }
    }

    private static String serializeMap(GameMap map) {
        StringBuilder sb = new StringBuilder();
        sb.append(map.getWidth()).append(" ").append(map.getHeight()).append("\n");

        for (int y = 0; y < map.getHeight(); y++) {
            for (int x = 0; x < map.getWidth(); x++) {
                sb.append(cellToChar(map.getCell(x, y)));
            }
            sb.append("\n");
        }
        return sb.toString();
    }

    private static char cellToChar(Cell cell) {
        if (cell.getActor() instanceof Skeleton) {
            return 's';
        } else if (cell.getActor() instanceof Web) {
            return 't';
        } else if (cell.getActor() instanceof Ghost) {
            return 'g';
        } else if (cell.getActor() instanceof FinalBoss) {
            return 'z';
        }else if (cell.getActor() instanceof Dobby) {
            return 'y';
        }else if (cell.getActor() instanceof Villager) {
            return 'i';
        }else if (cell.getItem() instanceof Sword) {
            return 'w';
        } else if (cell.getItem() instanceof Key) {
            return 'k';
        } else if (cell.getItem() instanceof Armor) {
            return 'a';
        } else if (cell.getItem() instanceof BaseballBat) {
            return 'b';
        } else if (cell.getItem() instanceof HealthPotion) {
            return 'h';
        } else if (cell.getItem() instanceof Cheese) {
            return 'e';
        }
        else if (cell.getTerrainObject() != null) {
            switch (cell.getTerrainObject().getTileName()) {
                case "tree":
                    return 'f';
                case "diffTree":
                    return 'd';
                case "door":
                    return 'o';
                case "water":
                    return 'v';
                case "bridge":
                    return '=';
                case "road":
                    return 'r';
                case "^":
                    return '^';
                case "ˇ":
                    return 'ˇ';
                case "<":
                    return '<';
                case ">":
                    return '>';
            }
        }

        switch (cell.getType()) {
            case WALL:
                return '#';
            case FLOOR:
                return '.';
            case SAVE:
                return 'm';
            case LOAD:
                return 'l';
            case EMPTY:
            default:
                return ' ';
        }
    }

    private static Item createItem(String itemName, Cell temporaryCell) {
        Item item;
        switch (itemName) {
            case "Sword":
                item = new Sword(temporaryCell);
                break;
            case "Armor":
                item = new Armor(temporaryCell);
                break;
            case "Baseball bat":
                item = new BaseballBat(temporaryCell);
                break;
            case "Key":
                item = new Key(temporaryCell);
                break;
            case "Health potion":
                item = new HealthPotion(temporaryCell);
                break;
            case "Cheese":
                item = new Cheese(temporaryCell);
                break;
            default:
                throw new IllegalArgumentException("Ismeretlen item: " + itemName);
        }
        temporaryCell.setItem(null); // ne maradjon a földön, a player zsebében lesz
        return item;
    }
}


    /*public static void main(String[] args) {
        GameDatabaseManager manager = new GameDatabaseManager();
        manager.createTableIfNotExists();

        // 1. Betöltjük az igazi map1.txt-t
        GameMap originalMap = MapLoader.loadMap();
        Player originalPlayer = originalMap.getPlayer();

        // Adjunk hozzá pár itemet a playerhez, hogy az inventory mentését is teszteljük
        originalPlayer.addItem(new Sword(originalPlayer.getCell()));
        originalPlayer.getCell().setItem(null); // ne maradjon a földön

        System.out.println("--- MENTÉS ELŐTT ---");
        System.out.println("Player pozíció: " + originalPlayer.getCell().getX() + ", " + originalPlayer.getCell().getY());
        System.out.println("Player health: " + originalPlayer.getHealth());
        System.out.println("Inventory: " + originalPlayer.getItemsName());

        // 2. Mentés
        manager.save(originalMap);

        // 3. Betöltés (egy teljesen új GameMap objektumba)
        GameMap loadedMap = manager.load();
        Player loadedPlayer = loadedMap.getPlayer();

        System.out.println("--- BETÖLTÉS UTÁN ---");
        System.out.println("Player pozíció: " + loadedPlayer.getCell().getX() + ", " + loadedPlayer.getCell().getY());
        System.out.println("Player health: " + loadedPlayer.getHealth());
        System.out.println("Inventory: " + loadedPlayer.getItemsName());
        System.out.println("Map mérete: " + loadedMap.getWidth() + "x" + loadedMap.getHeight());

    }*/
