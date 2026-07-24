package com.codecool.dungeoncrawl.ui.elements;

import com.codecool.dungeoncrawl.data.actors.Actor;
import com.codecool.dungeoncrawl.data.actors.Monster;
import javafx.geometry.Insets;
import javafx.scene.control.Label;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.ColumnConstraints;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.Priority;

import java.util.Arrays;

public class StatusPane {
    public static final String[] DIRECTIONS = { "above: ", "below: ", "on the left: ", "on the right: " };
    public static final int RIGHT_PANEL_WIDTH = 250;
    public static final int RIGHT_PANEL_PADDING = 10;
    private final GridPane ui;
    private final Label healthTextLabel;
    private final Label healthValueLabel;
    private final Label inventoryTextLabel;
    private final Label inventoryListLabel;
    private final Label playerDamageTextLabel;
    private final Label playerDamageValueLabel;
    private Label monstersHealthTextLabel;
    private Label monstersHealthValuesLabel;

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


        displayMonstersHealthLabels();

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

    public void setMonstersHealthLabels(Actor[] actors) {
        hideMonstersHealthLabels();

        if (Arrays.stream(actors).anyMatch(actor -> actor instanceof Monster)) {
            StringBuilder text = new StringBuilder();
            for (int i = 0; i < actors.length; i++) {
                if (actors[i] != null) text.append(actors[i].toString()).append(" ").append(DIRECTIONS[i]).append(actors[i].getHealth()).append("\n");
            }
            displayMonstersHealthLabels();
            monstersHealthValuesLabel.setText(text.toString());
        }
    }

    private void hideMonstersHealthLabels() {
        try {
            ui.getChildren().remove(monstersHealthTextLabel);
            ui.getChildren().remove(monstersHealthValuesLabel);
        } catch (RuntimeException ignored) { }
    }

    private void displayMonstersHealthLabels() {
        monstersHealthTextLabel = new Label("Monsters HP: ");
        monstersHealthTextLabel.setWrapText(true);
        ui.add(monstersHealthTextLabel, 0, 3);

        monstersHealthValuesLabel = new Label();
        ui.add(monstersHealthValuesLabel, 1, 3);
    }
}
