package com.codecool.dungeoncrawl.ui.keyeventhandler;

import com.codecool.dungeoncrawl.data.GameMap;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;

import java.util.Set;

public interface KeyHandler {
    KeyCode perform(KeyEvent event, GameMap map);
    Set<KeyCode> getCodes();
}
