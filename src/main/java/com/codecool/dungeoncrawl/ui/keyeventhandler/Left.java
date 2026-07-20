package com.codecool.dungeoncrawl.ui.keyeventhandler;

import com.codecool.dungeoncrawl.data.GameMap;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;

public class Left implements KeyHandler {
    public static final KeyCode code = KeyCode.LEFT;

    @Override
    public void perform(KeyEvent event, GameMap map) {
        if(code.equals(event.getCode())
                && map.getNeighborCell(-1, 0).getType().getTileName().equals("floor")
                && map.getNeighborCell(-1, 0).getActor() == null
        )
            map.getPlayer().move(-1, 0);
    }
}
