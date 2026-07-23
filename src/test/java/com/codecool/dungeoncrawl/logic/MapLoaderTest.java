package com.codecool.dungeoncrawl.logic;

import com.codecool.dungeoncrawl.data.CellType;
import com.codecool.dungeoncrawl.data.GameMap;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class MapLoaderTest {

    @Test
    void loadMapParsesWidthAndHeight() {

        String mapText = "3 2\n" +
                "###\n" +
                "#.#\n";

        GameMap map = MapLoader.loadMap(mapText);

        assertEquals(3, map.getWidth());
        assertEquals(2, map.getHeight());
    }

    @Test
    void loadMapSetsCellTypesCorrectly() {
        String mapText = "3 1\n" +
                "#.#\n";

        GameMap map = MapLoader.loadMap(mapText);

        assertEquals(CellType.WALL, map.getCell(0, 0).getType());
        assertEquals(CellType.FLOOR, map.getCell(1, 0).getType());
        assertEquals(CellType.WALL, map.getCell(2, 0).getType());
    }

    @Test
    void loadMapSetsPlayerOnCorrectCell() {
        // Arrange
        String mapText = "3 1\n" +
                ".@.\n";

        // Act
        GameMap map = MapLoader.loadMap(mapText);

        // Assert
        assertNotNull(map.getPlayer());
        assertEquals(1, map.getPlayer().getX());
        assertEquals(0, map.getPlayer().getY());
    }

    @Test
    void loadMapThrowsExceptionForUnknownCharacter() {
        // Arrange
        String mapText = "3 1\n" +
                ".X.\n";

        // Act & Assert
        assertThrows(RuntimeException.class, () -> MapLoader.loadMap(mapText));
    }
}
