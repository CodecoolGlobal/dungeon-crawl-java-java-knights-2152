package com.codecool.dungeoncrawl.ui.keyeventhandler;

import com.codecool.dungeoncrawl.data.GameMap;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import java.util.Set;

public class Down implements KeyHandler {
    public static final Set<KeyCode> CODES = Set.of(KeyCode.DOWN, KeyCode.S);

    @Override
    public KeyCode perform(KeyEvent event, GameMap map) {
        if (CODES.contains(event.getCode()) && map.getPlayer().getHealth() > 0) {
            map.getPlayer().move(0, 1);
            return event.getCode();
        }
        return null;
    }

    @Override
    public Set<KeyCode> getCodes() {
        return CODES;
    }
}
