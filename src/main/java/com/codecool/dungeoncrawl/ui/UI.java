package com.codecool.dungeoncrawl.ui;

import com.codecool.dungeoncrawl.data.Cell;
import com.codecool.dungeoncrawl.data.actors.Actor;
import com.codecool.dungeoncrawl.data.actors.Player;
import com.codecool.dungeoncrawl.logic.GameLogic;
import com.codecool.dungeoncrawl.ui.elements.MainStage;
import com.codecool.dungeoncrawl.ui.keyeventhandler.KeyHandler;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.input.KeyEvent;
import javafx.scene.paint.Color;
import javafx.stage.Stage;

import java.util.*;

public class UI {
    private Canvas canvas;
    private GraphicsContext context;

    private MainStage mainStage;
    private GameLogic logic;
    private Set<KeyHandler> keyHandlers;
    private List<Integer> playerPosition;

    public UI(GameLogic logic, Set<KeyHandler> keyHandlers) {
        this.canvas = new Canvas(
                logic.getMapWidth() * Tiles.TILE_WIDTH,
                logic.getMapHeight() * Tiles.TILE_WIDTH);
        this.logic = logic;
        this.context = canvas.getGraphicsContext2D();
        this.mainStage = new MainStage(canvas);
        this.keyHandlers = keyHandlers;
        this.playerPosition = new ArrayList<>();
    }

    public void setUpPain(Stage primaryStage) {
        Scene scene = mainStage.getScene();
        primaryStage.setScene(scene);
        logic.setup();
        refresh();
        scene.setOnKeyPressed(this::onKeyPressed);
    }

    private void onKeyPressed(KeyEvent keyEvent) {
        for (KeyHandler keyHandler : keyHandlers) {
            keyHandler.perform(keyEvent, logic.getMap());
        }
        logic.checkSaveOrLoad();
        refresh();
    }

    public void refresh() {
        context.setFill(Color.BLACK);
        context.fillRect(0, 0, canvas.getWidth(), canvas.getHeight());
        for (int x = 0; x < logic.getMapWidth(); x++) {
            for (int y = 0; y < logic.getMapHeight(); y++) {
                Cell cell = logic.getCell(x, y);
                if (cell.getActor() != null) {
                    Tiles.drawTile(context, cell.getActor(), x, y);
                    if (cell.getActor() instanceof Player) refreshPlayerPosition(x, y);
                } else if (cell.getItem() != null) {
                    Tiles.drawTile(context, cell.getItem(), x, y);
                } else if (cell.getTerrainObject() != null) {
                    Tiles.drawTile(context, cell.getTerrainObject(), x, y);
                } else {
                    Tiles.drawTile(context, cell, x, y);
                }
            }
        }
        mainStage.setHealthLabelText(logic.getPlayerHealth());
        mainStage.setInventoryListText(logic.getPlayerInventory());
        mainStage.setDamageValueText(logic.getPlayerDamage());
        mainStage.setMonstersHealthText(getNeighborActors());
    }

    private void refreshPlayerPosition(int x, int y) {
        playerPosition.clear();
        playerPosition.add(0, x);
        playerPosition.add(1, y);
    }

    private Actor[] getNeighborActors() {
        Actor[] result = new Actor[4];
        Cell playerCell = logic.getCell(playerPosition.get(0), playerPosition.get(1));

        if (playerCell.getNeighbor(0, -1).getActor() != null) result[0] = playerCell.getNeighbor(0, -1).getActor(); // Upward neighbour
        if (playerCell.getNeighbor(0, 1).getActor() != null) result[1] = playerCell.getNeighbor(0, 1).getActor(); // Downward neighbour
        if (playerCell.getNeighbor(-1, 0).getActor() != null) result[2] = playerCell.getNeighbor(-1, 0).getActor(); // Leftward neighbour
        if (playerCell.getNeighbor(1, 0).getActor() != null) result[3] = playerCell.getNeighbor(1, 0).getActor(); // Rightward neighbour

        return result;
    }
}
