package com.codecool.dungeoncrawl.ui.elements;

import com.codecool.dungeoncrawl.data.actors.Actor;
import com.codecool.dungeoncrawl.data.actors.Npc;
import com.codecool.dungeoncrawl.data.actors.Villager;
import javafx.geometry.Insets;
import javafx.scene.control.Label;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.ColumnConstraints;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.Priority;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;

import java.util.Arrays;

public class StatusPane {
    public static final String[] DIRECTIONS = {"above: ", "below: ", "on the left: ", "on the right: "};
    public static final int RIGHT_PANEL_WIDTH = 250;
    public static final int RIGHT_PANEL_PADDING = 10;
    private final GridPane ui;
    private final Label healthTextLabel;
    private final Label healthValueLabel;
    private final Label inventoryTextLabel;
    private final Label inventoryListLabel;
    private final Label playerDamageTextLabel;
    private final Label playerDamageValueLabel;
    private Label infoLabel;
    private Label infoContent;

    public StatusPane() {
        ui = new GridPane();
        healthTextLabel = new Label("Player HP: ");
        healthValueLabel = new Label();

        inventoryTextLabel = new Label("Inventory: ");
        inventoryListLabel = new Label();
        inventoryListLabel.setWrapText(true);
        inventoryListLabel.setMaxWidth(RIGHT_PANEL_WIDTH - 2 * RIGHT_PANEL_PADDING);

        playerDamageTextLabel = new Label("Player damage: ");
        playerDamageTextLabel.setWrapText(true);
        playerDamageValueLabel = new Label();
    }

    public BorderPane build() {
        ui.setPrefWidth(RIGHT_PANEL_WIDTH);
        ui.setPadding(new Insets(RIGHT_PANEL_PADDING));

        ColumnConstraints labelColumn = new ColumnConstraints();
        labelColumn.setMinWidth(90);
        labelColumn.setPrefWidth(90);

        ColumnConstraints valueColumn = new ColumnConstraints();
        valueColumn.setHgrow(Priority.ALWAYS);

        ui.getColumnConstraints().addAll(labelColumn, valueColumn);

        ui.setVgap(10);

        ui.add(healthTextLabel, 0, 0);
        ui.add(healthValueLabel, 1, 0);

        ui.add(playerDamageTextLabel, 0, 1);
        ui.add(playerDamageValueLabel, 1, 1);

        ui.add(inventoryTextLabel, 0, 2);
        ui.add(inventoryListLabel, 1, 2);

        displayInfo();

        BorderPane borderPane = new BorderPane();
        borderPane.setRight(ui);
        return borderPane;
    }

    public void setHealthValue(String text) {
        healthValueLabel.setText(text);
    }

    public void setInventoryList(String text) {
        inventoryListLabel.setText(text);
    }

    public void setPlayerDamageValueLabel(String text) {
        playerDamageValueLabel.setText(text);
    }

    public void setNeighbourInfoLabels(Actor[] actors) {
        hideMonstersHealthLabels();

        if (Arrays.stream(actors).anyMatch(actor -> actor instanceof Npc)) {
            StringBuilder text = new StringBuilder();
            for (int i = 0; i < actors.length; i++) {
                if (actors[i] != null) {
                    boolean isEnemy = !(actors[i] instanceof Villager);
                    if (isEnemy) {
                        text.append(actors[i].toString()).append(" ").append(DIRECTIONS[i]).append(actors[i].getHealth()).append("\n");
                    } else if (actors[i] instanceof Villager) {
                        text.append("Move towards the Villager...");
                    }
                }
            }
            displayInfo();
            infoContent.setText(text.toString());
        }
    }

    private void hideMonstersHealthLabels() {
        try {
            ui.getChildren().remove(infoLabel);
            ui.getChildren().remove(infoContent);
        } catch (RuntimeException ignored) {
        }
    }

    private void displayInfo() {
        infoLabel = new Label("Info: ");
        infoLabel.setWrapText(true);
        ui.add(infoLabel, 0, 3);

        infoContent = new Label();
        infoContent.setWrapText(true);
        ui.add(infoContent, 1, 3);
    }
}
