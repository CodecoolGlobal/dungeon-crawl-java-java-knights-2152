package com.codecool.dungeoncrawl.ui.elements;

import com.codecool.dungeoncrawl.data.actors.Actor;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.layout.BorderPane;

public class MainStage {
    private Canvas canvas;
    private Scene scene;
    private StatusPane statusPane;

    public MainStage(Canvas canvas) {
        this.canvas = canvas;
        statusPane = new StatusPane();
        scene = setUpScene();
    }

    private Scene setUpScene() {
        BorderPane borderPane = statusPane.build();
        borderPane.setCenter(canvas);
        return new Scene(borderPane);
    }

    public Scene getScene() {
        return scene;
    }

    public void setHealthLabelText(String text) {
        this.statusPane.setHealthValue(text);
    }

    public void setInventoryListText(String text) {
        this.statusPane.setInventoryList(text);
    }

    public void setDamageValueText(String text) {
        this.statusPane.setPlayerDamageValueLabel(text);
    }

    public void setMonstersHealthText(Actor[] actors) {
        this.statusPane.setMonstersHealthLabels(actors);
    }
}
