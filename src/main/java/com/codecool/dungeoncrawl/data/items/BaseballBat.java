package com.codecool.dungeoncrawl.data.items;

import com.codecool.dungeoncrawl.data.Cell;

public class BaseballBat extends Item{
    public BaseballBat(Cell cell) {
        super(cell);
    }

    @Override
    public String getTileName() {
        return "baseballBat";
    }
}
