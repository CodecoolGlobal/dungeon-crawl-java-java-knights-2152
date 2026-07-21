package com.codecool.dungeoncrawl.data.actors;

import com.codecool.dungeoncrawl.data.Cell;
import com.codecool.dungeoncrawl.data.items.*;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

public class Player extends Actor {

    private final List<Item> inventory;
    private int damage;
    private int armory;

    public Player(Cell cell) {
        super(cell, 10);
        inventory = new ArrayList<>();
        damage = 5;
    }

    public String getTileName() {
        return "player";
    }

    public List<Item> getInventory() {
        return Collections.unmodifiableList(inventory);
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
        if (!cell.getNeighbor(dx, dy).getType().getTileName().equals("floor")
                || cell.getNeighbor(dx, dy).getActor() != null) {
            return;
        }

        Cell nextCell = cell.getNeighbor(dx, dy);
        cell.setActor(null);

        if (cell.getNeighbor(dx, dy).getActor() instanceof Monster) {
            attack(nextCell);
        }

        nextCell.setActor(this);
        cell = nextCell;

        if (cell.getItem() != null) {
            addItem(cell.getItem());
            cell.setItem(null);
            System.out.println(getInventory().toString());
        }
    }

    @Override
    public void attack(Cell nextCell) {
        for (Item item : inventory) {
            if (item.getItemType().equals(ItemType.WEAPON)) {
                if (item.getAbility() >= damage) {
                    damage = item.getAbility();
                }
            }
        }
        // Monster health lecsökken a mi damageünk számával
        int monsterNewHealth = nextCell.getActor().getHealth() - damage;
        nextCell.getActor().setHealth(monsterNewHealth);

        // Mi megsebződünk a monster damage számával mínusz az armor értéke
        if (monsterNewHealth > 0 && nextCell.getActor() instanceof Monster) {
            setHealth(getHealth() - ((Monster) nextCell.getActor()).getDamage());
        }
    }
}
