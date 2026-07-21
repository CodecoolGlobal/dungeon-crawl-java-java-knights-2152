package com.codecool.dungeoncrawl.data.items;

import com.codecool.dungeoncrawl.data.Cell;

public class HealthPotion extends Item {

    private int healAmount;

    public HealthPotion(Cell cell) {
        super(cell);
        this.ability = Ability.HEALER;
        this.healAmount = 5;
        this.itemName = "Health potion";
    }

    @Override
    public String getTileName() {
        return "healthPotion";
    }

    public int getHealAmount() {
        return healAmount;
    }
}
