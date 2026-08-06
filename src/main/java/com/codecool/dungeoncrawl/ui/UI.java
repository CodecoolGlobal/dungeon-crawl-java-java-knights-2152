package com.codecool.dungeoncrawl.ui;

import com.codecool.dungeoncrawl.data.Cell;
import com.codecool.dungeoncrawl.data.TerrainObjects.Arrow;
import com.codecool.dungeoncrawl.data.actors.Actor;
import com.codecool.dungeoncrawl.data.actors.Npc;
import com.codecool.dungeoncrawl.data.actors.NpcType;
import com.codecool.dungeoncrawl.data.actors.Player;
import com.codecool.dungeoncrawl.logic.GameLogic;
import com.codecool.dungeoncrawl.ui.elements.MainStage;
import com.codecool.dungeoncrawl.ui.keyeventhandler.KeyHandler;
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import javafx.scene.paint.Color;
import javafx.stage.Stage;
import javafx.util.Duration;
import java.util.Set;

public class UI {
    private Canvas canvas;
    private GraphicsContext context;
    private MainStage mainStage;
    private GameLogic logic;
    private Set<KeyHandler> keyHandlers;
    private Timeline timeline;

    public UI(GameLogic logic, Set<KeyHandler> keyHandlers) {
        this.canvas = new Canvas(
                logic.getMapWidth() * Tiles.TILE_WIDTH,
                logic.getMapHeight() * Tiles.TILE_WIDTH);
        this.logic = logic;
        this.context = canvas.getGraphicsContext2D();
        this.mainStage = new MainStage(canvas);
        this.keyHandlers = keyHandlers;
    }

    public void setUpPain(Stage primaryStage) {
        Scene scene = mainStage.getScene();
        primaryStage.setScene(scene);
        logic.setup();
        refresh();
        setMonsterPositionsRefreshTimer();
        scene.setOnKeyPressed(this::onKeyPressed);
    }

    private void onKeyPressed(KeyEvent keyEvent) {
        for (KeyHandler keyHandler : keyHandlers) {
            if ((logic.getPlayerDamage() > 0 && keyHandler.perform(keyEvent, logic.getMap()))
                    || (logic.getPlayerDamage() <= 0 && keyHandler.getCodes().equals(KeyCode.ENTER))) { // ENTER to be replaced with grenade trigger key
                logic.checkSaveOrLoad();
                refresh();
            }
        }
    }

    public void refresh() {
        context.setFill(Color.BLACK);
        context.fillRect(0, 0, canvas.getWidth(), canvas.getHeight());
        for (int x = 0; x < logic.getMapWidth(); x++) {
            for (int y = 0; y < logic.getMapHeight(); y++) {
                Cell cell = logic.getCell(x, y);
                Actor cellActor = cell.getActor();
                if (cellActor != null && cellActor.getHealth() <= 0) cellActor = null;
                if (cellActor != null) {
                    Tiles.drawTile(context, cellActor, x, y);
                    if (cellActor instanceof Player) logic.setPlayerPosition(x, y);
                    if ((cellActor instanceof Npc) && ((Npc) cellActor).getBehavior().equals(NpcType.AGGRESSIVE))
                        logic.getMap().aggressiveNpcPositions.add((Npc) cellActor);
                } else if (cell.getItem() != null) {
                    Tiles.drawTile(context, cell.getItem(), x, y);
                } else if (cell.getTerrainObject() != null) {
                    Tiles.drawTile(context, cell.getTerrainObject(), x, y);
                } else {
                    Tiles.drawTile(context, cell, x, y);
                }
            }
        }
        mainStage.setHealthLabelText(logic.getPlayerHealth() > 0 ? Integer.toString(logic.getPlayerHealth()) : "YOU DIED!");
        mainStage.setInventoryListText(logic.getPlayerInventory());
        mainStage.setDamageValueText(Integer.toString(logic.getPlayerDamage()));
        mainStage.setMonstersHealthText(logic.getNeighbourActors());

        handleLevelChange();
    }

    private void handleLevelChange() {
        Cell playerCell = logic.getCell(logic.getPlayerPosition().get("X"), logic.getPlayerPosition().get("Y"));
        if (playerCell.getTerrainObject() instanceof Arrow) {
            logic.changeLevel(logic.getCurrentLevel() + ((Arrow) playerCell.getTerrainObject()).getDirection());
        }
    }

    private void setMonsterPositionsRefreshTimer() {
        KeyFrame keyFrame = new KeyFrame(Duration.millis(500),
                event -> {
                    logic.getMap().updateAggressiveMonsterPositions();
                    refresh();
                });

        this.timeline = new Timeline(keyFrame);
        timeline.setCycleCount(Timeline.INDEFINITE);

        timeline.play();
    }


}
