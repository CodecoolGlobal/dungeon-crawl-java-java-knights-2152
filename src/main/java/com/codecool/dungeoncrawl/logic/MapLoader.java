package com.codecool.dungeoncrawl.logic;

import com.codecool.dungeoncrawl.data.TerrainObjects.Arrow;
import com.codecool.dungeoncrawl.data.TerrainObjects.TerrainObject;
import com.codecool.dungeoncrawl.data.TerrainObjects.TerrainType;
import com.codecool.dungeoncrawl.data.Cell;
import com.codecool.dungeoncrawl.data.CellType;
import com.codecool.dungeoncrawl.data.GameMap;
import com.codecool.dungeoncrawl.data.actors.*;
import com.codecool.dungeoncrawl.data.items.*;

import java.io.InputStream;
import java.util.Scanner;

public class MapLoader {

    public static GameMap loadMap(int stage) {
        InputStream is = MapLoader.class.getResourceAsStream("/map" + stage + ".txt");
        Scanner scanner = new Scanner(is);
        return loadMap(scanner);
    }

    public static GameMap loadMap(String mapText) {
        Scanner scanner = new Scanner(mapText);
        return loadMap(scanner);
    }

    private static GameMap loadMap(Scanner scanner) {
        int width = scanner.nextInt();
        int height = scanner.nextInt();

        scanner.nextLine(); // empty line

        GameMap map = new GameMap(width, height, CellType.EMPTY);
        for (int y = 0; y < height; y++) {
            String line = scanner.nextLine();
            for (int x = 0; x < width; x++) {
                if (x < line.length()) {
                    Cell cell = map.getCell(x, y);
                    switch (line.charAt(x)) {
                        case ' ':
                            cell.setType(CellType.EMPTY);
                            break;
                        case '#':
                            cell.setType(CellType.WALL);
                            break;
                        case 'f':
                            cell.setType(CellType.WALL);
                            new TerrainObject(cell, TerrainType.TREE);
                            break;
                        case 'd':
                            cell.setType(CellType.WALL);
                            new TerrainObject(cell, TerrainType.DIFFTREE);
                            break;
                        case 'o':
                            cell.setType(CellType.DOOR); // ternary operatorral megcsinalni, ha nincs key az inventoryba akk wall, ha van akk floor
                            new TerrainObject(cell, TerrainType.DOOR);
                            break;
                        case 'v':
                            cell.setType(CellType.WALL);
                            new TerrainObject(cell, TerrainType.WATER);
                            break;
                        case '=':
                            cell.setType(CellType.FLOOR);
                            new TerrainObject(cell, TerrainType.BRIDGE);
                            break;
                        case 'r':
                            cell.setType(CellType.FLOOR);
                            new TerrainObject(cell, TerrainType.ROAD);
                            break;
                        case '.':
                            cell.setType(CellType.FLOOR);
                            break;
                        case 's':
                            cell.setType(CellType.FLOOR);
                            new Skeleton(cell, NpcType.DEFENSIVE, 10, 8);
                            break;
                        case 't':
                            cell.setType(CellType.FLOOR);
                            new Web(cell, NpcType.PEACEFUL, 6, 0);
                            break;
                        case 'g':
                            cell.setType(CellType.FLOOR);
                            new Ghost(cell, NpcType.AGGRESSIVE, 42, 5);
                            break;
                        case 'i':
                            cell.setType(CellType.FLOOR);
                            new Villager(cell, NpcType.COMMUNICATIVE, 1000, 0);
                            break;
                        case 'y':
                            cell.setType(CellType.FLOOR);
                            new Dobby(cell, NpcType.FRIENDLY, 100, 12);
                            break;
                        case 'b':
                            cell.setType(CellType.FLOOR);
                            new BaseballBat(cell);
                            break;
                        case 'x':
                            cell.setType(CellType.FLOOR);
                            new Bomb(cell);
                            break;
                        case 'w':
                            cell.setType(CellType.FLOOR);
                            new Sword(cell);
                            break;
                        case 'a':
                            cell.setType(CellType.FLOOR);
                            new Armor(cell);
                            break;
                        case 'h':
                            cell.setType(CellType.FLOOR);
                            new HealthPotion(cell);
                            break;
                        case 'e':
                            cell.setType(CellType.FLOOR);
                            new Grenade(cell);
                            break;
                        case 'k':
                            cell.setType(CellType.FLOOR);
                            new Key(cell);
                            break;
                        case 'm':
                            cell.setType(CellType.SAVE);
                            break;
                        case 'l':
                            cell.setType(CellType.LOAD);
                            break;
                        case '@':
                            cell.setType(CellType.FLOOR);
                            map.setPlayer(new Player(cell));
                            break;
                        case 'z':
                            cell.setType(CellType.FLOOR);
                            new FinalBoss(cell, NpcType.AGGRESSIVE, 100, 15);
                            break;
                        case '^':
                            cell.setType(CellType.FLOOR);
                            new Arrow(cell, TerrainType.UP, -1);
                            break;
                        case 'ˇ':
                            cell.setType(CellType.FLOOR);
                            new Arrow(cell, TerrainType.DOWN, 1);
                            break;
                        case '<':
                            cell.setType(CellType.FLOOR);
                            new Arrow(cell, TerrainType.LEFT, -1);
                            break;
                        case '>':
                            cell.setType(CellType.FLOOR);
                            new Arrow(cell, TerrainType.RIGHT, 1);
                            break;
                        default:
                            throw new RuntimeException("Unrecognized character: '" + line.charAt(x) + "'");
                    }
                }
            }
        }
        return map;
    }
}
