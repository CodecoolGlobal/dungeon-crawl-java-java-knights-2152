package com.codecool.dungeoncrawl.logic;

import com.codecool.dungeoncrawl.data.CellType;
import com.codecool.dungeoncrawl.data.GameMap;
import com.codecool.dungeoncrawl.data.actors.Player;
import com.codecool.dungeoncrawl.data.items.Sword;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;

class GameLogicTest {

    @Test
    void changeLevelKeepsPlayerStateAndPreviouslyChangedMap() {
        GameLogic logic = new GameLogic();
        GameMap firstMap = logic.getMap();
        Player player = firstMap.getPlayer();

        player.setHealth(73);
        player.setDamage(19);
        Sword sword = new Sword(player.getCell());
        player.addItem(sword);
        player.getCell().setItem(null);
        firstMap.getCell(1, 1).setType(CellType.WALL);

        logic.changeLevel(2);

        assertEquals(2, logic.getCurrentLevel());
        assertSame(player, logic.getMap().getPlayer());
        assertEquals(1, player.getX());
        assertEquals(5, player.getY());
        assertEquals(73, player.getHealth());
        assertEquals(19, player.getDamage());
        assertEquals(1, player.getInventory().size());

        logic.changeLevel(1);

        assertEquals(1, logic.getCurrentLevel());
        assertSame(firstMap, logic.getMap());
        assertSame(player, logic.getMap().getPlayer());
        assertEquals(10, player.getX());
        assertEquals(1, player.getY());
        assertEquals(CellType.WALL, firstMap.getCell(1, 1).getType());
    }
}
