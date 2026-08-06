package com.codecool.dungeoncrawl.ui.elements;

import com.codecool.dungeoncrawl.data.actors.Actor;
import com.codecool.dungeoncrawl.data.actors.Dobby;
import com.codecool.dungeoncrawl.data.actors.Npc;
import com.codecool.dungeoncrawl.data.actors.Villager;
import javafx.geometry.Insets;
import javafx.scene.control.Label;
import javafx.scene.layout.*;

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
        ui.setPadding(new Insets(RIGHT_PANEL_PADDING));
        ui.setVgap(10);

        ColumnConstraints labelColumn = new ColumnConstraints();
        labelColumn.setMinWidth(90);

        ColumnConstraints valueColumn = new ColumnConstraints();
        valueColumn.setHgrow(Priority.ALWAYS);

        ui.getColumnConstraints().addAll(labelColumn, valueColumn);

        ui.add(healthTextLabel, 0, 0);
        ui.add(healthValueLabel, 1, 0);

        ui.add(playerDamageTextLabel, 0, 1);
        ui.add(playerDamageValueLabel, 1, 1);

        ui.add(inventoryTextLabel, 0, 2);
        ui.add(inventoryListLabel, 1, 2);

        displayInfo();

        BorderPane root = new BorderPane();
        root.setPrefWidth(RIGHT_PANEL_WIDTH);

        root.setCenter(ui);
        root.setBottom(createControlsPane());

        BorderPane borderPane = new BorderPane();
        borderPane.setRight(root);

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
                    boolean isEnemy = !(actors[i] instanceof Villager) && !(actors[i] instanceof Dobby);
                    if (isEnemy) {
                        text.append(actors[i].toString()).append(" ").append(DIRECTIONS[i]).append(actors[i].getHealth()).append("\n");
                    } else if (actors[i] instanceof Villager) {
                        text.append("Go closer to the Villager...");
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

    private VBox createControlsPane() {
        Label controlsLabel = new Label("Controls:");

        GridPane controlsGrid = new GridPane();
        controlsGrid.setHgap(10);
        controlsGrid.setVgap(4);

        addControlRow(controlsGrid, 0, "↑ / W", "Move up");
        addControlRow(controlsGrid, 1, "↓ / S", "Move down");
        addControlRow(controlsGrid, 2, "← / A", "Move left");
        addControlRow(controlsGrid, 3, "→ / D", "Move right");
        addControlRow(controlsGrid, 4, "G", "Special skill");

        Label hint = new Label(
                "To use your special skill, you have to own a piece of cheese. Be careful with it!"
        );
        hint.setWrapText(true);
        hint.setMaxWidth(RIGHT_PANEL_WIDTH - 2 * RIGHT_PANEL_PADDING);

        VBox controls = new VBox(8);
        controls.setPadding(new Insets(10));
        controls.getChildren().addAll(controlsLabel, controlsGrid, hint);

        return controls;
    }

    private void addControlRow(GridPane grid, int row, String key, String description) {
        Label keyLabel = new Label(key);

        Label descriptionLabel = new Label(description);

        grid.add(keyLabel, 0, row);
        grid.add(descriptionLabel, 1, row);
    }
}
