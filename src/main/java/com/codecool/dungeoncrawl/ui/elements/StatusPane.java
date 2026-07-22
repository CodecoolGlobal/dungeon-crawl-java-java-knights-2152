package com.codecool.dungeoncrawl.ui.elements;

import javafx.geometry.Insets;
import javafx.scene.control.Label;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.ColumnConstraints;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.Priority;

public class StatusPane {
    public static final int RIGHT_PANEL_WIDTH = 200;
    public static final int RIGHT_PANEL_PADDING = 10;
    private GridPane ui;
    private Label healthTextLabel;
    private Label healthValueLabel;
    private Label inventoryTextLabel;
    private Label inventoryListLabel;
    private Label playerDamageTextLabel;
    private Label playerDamageValueLabel;

    public StatusPane() {
        ui = new GridPane();
        healthTextLabel = new Label("Health: ");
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
        labelColumn.setMinWidth(70);
        labelColumn.setPrefWidth(70);

        ColumnConstraints valueColumn = new ColumnConstraints();
        valueColumn.setHgrow(Priority.ALWAYS);

        ui.getColumnConstraints().addAll(labelColumn, valueColumn);

        ui.add(healthTextLabel, 0, 0);
        ui.add(healthValueLabel, 1, 0);

        ui.add(inventoryTextLabel, 0, 1);
        ui.add(inventoryListLabel, 1, 1);

        ui.add(playerDamageTextLabel, 0, 2);
        ui.add(playerDamageValueLabel, 1, 2);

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
}
