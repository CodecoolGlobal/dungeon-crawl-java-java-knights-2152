package com.codecool.dungeoncrawl.data.actors;

import com.codecool.dungeoncrawl.data.Cell;
import com.codecool.dungeoncrawl.data.CellType;
import com.codecool.dungeoncrawl.data.items.*;
import javafx.scene.control.Alert;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class Player extends Actor {

    private final List<Item> inventory;
    private int armory;
    private boolean gotTheKey;
    private Dobby dobby;

    public Player(Cell cell) {
        super(cell, 100, 5);
        this.inventory = new ArrayList<>();
        this.armory = 0;
    }

    public String getTileName() {
        String baseName = "player";
        String armory = (inventory.stream().anyMatch(item -> item.getItemType().equals(ItemType.WEAPON))) ? "Armed" : "Unarmed";
        String protection = (inventory.stream().anyMatch(item -> item.getItemType().equals(ItemType.ARMOR))) ? "Protected" : "Unprotected";
        return baseName.concat(armory).concat(protection);
    }

    @Override
    public String toString() {
        return "PLAYER";
    }

    public List<Item> getInventory() {
        return inventory;
    }

    public String getItemsName() {
        return inventory.stream()
                .map(Item::getItemName)
                .collect(Collectors.joining(", "));
    }

    public void addItem(Item item) {
        inventory.add(item);
    }

    public void removeItem(Item item) {
        if (item != null) inventory.remove(item);
    }

    public void restoreState(int health, int damage) {
        setHealth(health);
        setDamage(damage);
        calculateAbilities();
    }

    @Override
    public void setActorToNextCell(Cell targetCell) {
        if (targetCell.getActor() instanceof Dobby && this.dobby == null) {
            this.dobby = (Dobby) targetCell.getActor();
            dobby.follow();
        }
        if (dobby != null) {
            dobby.setActorToNextCell(this.cell);
        } else {
            cell.setActor(null);
        }
        targetCell.setActor(this);
        this.cell = targetCell;
    }

    @Override
    public boolean move(int dx, int dy) {
        if (getHealth() <= 0) return false;
        Cell nextCell = cell.getNeighbor(dx, dy);
        if (nextCell == null || getHealth() <= 0) return false;
        if (nextCell.getTileName().equals("door")
                && this.inventory.stream().anyMatch(item -> item.getTileName().equals("key"))) {
            nextCell.setType(CellType.FLOOR);
            removeItem(inventory.stream().filter(item -> item.getItemType().equals(ItemType.KEY)).findFirst().orElse(null));
            gotTheKey = false;
        }
        if (super.move(dx, dy)) addCellItemToInventory();
        return true;
    }

    @Override
    public void attack(Cell nextCell) {
        Actor attackedTarget = nextCell.getActor() instanceof Npc ? nextCell.getActor() : null;

        if (attackedTarget instanceof Villager) {
            showInformationPopup("The Villager says...", attackedTarget.talk());
            return;
        }
        if (attackedTarget instanceof Dobby && this.dobby == null) {
            showInformationPopup("Dobby says...", attackedTarget.talk());
        }

        if (attackedTarget != null && !(attackedTarget instanceof Dobby)) {
            calculateAbilities();

            // Monster health lecsökken a Player damage számával
            int monsterNewHealth = attackedTarget.getHealth() - getDamage();
            attackedTarget.setHealth(monsterNewHealth);

            // Player megsebződik a Monster damage számával mínusz az armor értéke (ha nagyobb mint 0)
            if (monsterNewHealth > 0) {
                setHealth(getHealth() - Math.max(attackedTarget.getDamage() - armory, 0));
            } else {
                if (attackedTarget instanceof FinalBoss) killFinalBoss();
                nextCell.setActor(null);
            }
        }
    }

    public void killFinalBoss() {
        if (dobby != null && dobby.isFollowing()) showInformationPopup("GAME OVER", "You killed the Final Boss and also freed Dobby :)\n YOU WON!");
        else showInformationPopup("GAME OVER", "You killed the Final Boss but did not save Dobby :(\n YOU FAILED!");
    }

    private void calculateAbilities() {
        armory = 0;
        for (Item item : inventory) {
            if (item.getItemType().equals(ItemType.WEAPON)) {
                if (item.getAbility() >= getDamage()) {
                    setDamage(item.getAbility());
                }
            } else if (item.getItemType().equals(ItemType.ARMOR)) {
                armory += item.getAbility();
            } else if (item.getItemType().equals(ItemType.KEY)) {
                gotTheKey = true;
            }
        }
    }

    private void addCellItemToInventory() {
        Item item = cell.getItem();
        if (item != null) {
            switch (item.getItemType()) {
                case HEALER -> setHealth(getHealth() + item.getAbility());
                case WEAPON -> {
                    addItem(item);
                    setDamage(getDamage() + item.getAbility());
                }
                default -> addItem(item);
            }
            cell.setItem(null);
        }
    }

    @Override
    public boolean isNeighbourCellInvalid(int dx, int dy) {
        if (cell.getNeighbor(dx, dy) == null) return true;
        return (!cell.getNeighbor(dx, dy).getType().equals(CellType.DOOR) || !gotTheKey) && super.isNeighbourCellInvalid(dx, dy);
    }

    public void showInformationPopup(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);

        alert.showAndWait();
    }
}
