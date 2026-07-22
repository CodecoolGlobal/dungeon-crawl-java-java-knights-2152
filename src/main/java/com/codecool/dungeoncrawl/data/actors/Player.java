package com.codecool.dungeoncrawl.data.actors;

import com.codecool.dungeoncrawl.data.Cell;
import com.codecool.dungeoncrawl.data.items.*;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class Player extends Actor {

    private final List<Item> inventory;
    private int armory;

    public Player(Cell cell) {
        super(cell, 10, 5);
        this.inventory = new ArrayList<>();
        this.armory = 0;
    }

    public String getTileName() {
        return "player";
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
        inventory.remove(item);
    }

    @Override
    public void move(int dx, int dy) {
        Cell nextCell = cell.getNeighbor(dx, dy);

        if (cell.getNeighbor(dx, dy).getActor() instanceof Monster) {
            attack(nextCell);
        }

        if (isNeighborCellInvalid(dx, dy)) {
            return;
        }

        setActorToNextCell(nextCell);

        addCellItemToInventory();
    }

    @Override
    public void attack(Cell nextCell) {
        Actor attackedTarget = nextCell.getActor();
        calculateAbilities();

        // Monster health lecsökken a mi damageünk számával
        int monsterNewHealth = attackedTarget.getHealth() - getDamage();
        attackedTarget.setHealth(monsterNewHealth);

        // Mi megsebződünk a monster damage számával mínusz az armor értéke
        if (nextCell.getActor() instanceof Monster) {
            if (monsterNewHealth > 0) {
                setHealth(getHealth() - ((nextCell.getActor()).getDamage() + armory));
            } else {
                nextCell.setActor(null);
            }
        }
    }

    private void calculateAbilities() {
        for (Item item : inventory) {
            if (item.getItemType().equals(ItemType.WEAPON)) {
                if (item.getAbility() >= getDamage()) {
                    setDamage(item.getAbility());
                }
            }
            if (item.getItemType().equals(ItemType.ARMOR)) {
                armory += item.getAbility();
            }
        }
        System.out.println("Damage: " + getDamage());
        System.out.println("Armory: " + armory);
    }

    private void addCellItemToInventory() {
        if (cell.getItem() != null) {
            addItem(cell.getItem());
            cell.setItem(null);
        }
    }
}
