package com.codecool.dungeoncrawl.data.TerrainObjects;

public enum TerrainType {

    TREE("tree"),
    WATER("water"),
    BRIDGE("bridge");

    private final String tileName;

    TerrainType(String tileName) {
        this.tileName = tileName;
    }

    public String getTileName() {
        return tileName;
    }
}
