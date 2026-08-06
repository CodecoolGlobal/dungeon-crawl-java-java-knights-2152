package com.codecool.dungeoncrawl.ui;

import com.codecool.dungeoncrawl.data.Drawable;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;

import java.util.HashMap;
import java.util.Map;

public class Tiles {
    public static int TILE_WIDTH = 32;

    private static Image tileset = new Image("/tiles.png", 543 * 2, 543 * 2, true, false);
    private static Map<String, Tile> tileMap = new HashMap<>();
    public static class Tile {
        public final int x, y, w, h;
        Tile(int i, int j) {
            x = i * (TILE_WIDTH + 2);
            y = j * (TILE_WIDTH + 2);
            w = TILE_WIDTH;
            h = TILE_WIDTH;
        }
    }

    static {
        tileMap.put("empty", new Tile(0, 0));
        tileMap.put("wall", new Tile(10, 17));
        tileMap.put("floor", new Tile(4, 0));
        tileMap.put("playerUnarmedUnprotected", new Tile(25, 0));
        tileMap.put("playerUnarmedProtected", new Tile(30, 0));
        tileMap.put("playerArmedUnprotected", new Tile(26, 0));
        tileMap.put("playerArmedProtected", new Tile(28, 0));
        tileMap.put("skeleton", new Tile(29, 6));
        tileMap.put("baseballBat", new Tile(0, 24));
        tileMap.put("sword", new Tile(1, 31));
        tileMap.put("armor", new Tile(0, 23));
        tileMap.put("healthPotion", new Tile(16, 25));
        tileMap.put("web", new Tile(2, 15));
        tileMap.put("ghost", new Tile(27, 8));
        tileMap.put("tree", new Tile(0,1));
        tileMap.put("water", new Tile(8,5));
        tileMap.put("save", new Tile(26, 28));
        tileMap.put("load", new Tile(25, 28));
        tileMap.put("bridge", new Tile(6,5));
        tileMap.put("road", new Tile(19,1));
        tileMap.put("diffTree", new Tile(4,1));
        tileMap.put("door", new Tile(3,9));
        tileMap.put("key", new Tile(16,23));
        tileMap.put("^", new Tile(28,20));
        tileMap.put("ˇ", new Tile(30,20));
        tileMap.put("<", new Tile(31,20));
        tileMap.put(">", new Tile(29,20));
        tileMap.put("villager", new Tile(24, 0));
        tileMap.put("dobby", new Tile(29, 2));
        tileMap.put("cheese", new Tile(18, 28));
        tileMap.put("finalBoss", new Tile(28, 6));
        tileMap.put("gas", new Tile(19, 1));
    }

    public static void drawTile(GraphicsContext context, Drawable d, int x, int y) {
        Tile tile = tileMap.get(d.getTileName());
        context.drawImage(tileset, tile.x, tile.y, tile.w, tile.h,
                x * TILE_WIDTH, y * TILE_WIDTH, TILE_WIDTH, TILE_WIDTH);
    }
}
