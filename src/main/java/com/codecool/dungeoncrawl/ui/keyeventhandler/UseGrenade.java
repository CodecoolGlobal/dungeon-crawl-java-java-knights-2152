package com.codecool.dungeoncrawl.ui.keyeventhandler;

import com.codecool.dungeoncrawl.data.GameMap;
import com.codecool.dungeoncrawl.data.items.Grenade;
import com.codecool.dungeoncrawl.data.items.Item;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;

import java.util.Set;

public class UseGrenade implements KeyHandler {

    public static final Set<KeyCode> CODES = Set.of(KeyCode.G);

    @Override
    public boolean perform(KeyEvent event, GameMap map) {
        if (CODES.contains(event.getCode())
                && map.getPlayer().getHealth() > 0) {

            for (Item item : map.getPlayer().getInventory()) {
                if (item instanceof Grenade grenade) {
                    grenade.use(map.getPlayer());
                    return true;
                }
            }
        }

        return false;
    }

    @Override
    public Set<KeyCode> getCodes() {
        return CODES;
    }
}
