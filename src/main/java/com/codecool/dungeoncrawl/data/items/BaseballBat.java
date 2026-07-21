package com.codecool.dungeoncrawl.data.items;

import com.codecool.dungeoncrawl.data.Cell;

public class BaseballBat extends Item{

    private int damage;

    public BaseballBat(Cell cell) {
        super(cell);
        this.ability = Ability.WEAPON;
        this.damage = 3;
        this.itemName = "Baseball bat";
    }

    @Override
    public String getTileName() {
        return "baseballBat";
    }

    public int getDamage() {
        return damage;
    }
}
