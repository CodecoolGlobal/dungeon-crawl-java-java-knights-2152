package com.codecool.dungeoncrawl.ui.keyeventhandler;

import com.codecool.dungeoncrawl.data.GameMap;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;

import java.util.Set;

public interface KeyHandler {
    boolean perform(KeyEvent event, GameMap map);
    Set<KeyCode> getCodes();
}
