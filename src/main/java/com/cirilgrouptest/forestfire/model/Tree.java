package com.cirilgrouptest.forestfire.model;

public enum Tree {
    ALIVE,
    BURNING,
    ASH;

    public boolean canBurn() {
        return this == ALIVE;
    }

    public boolean isBurning() {
        return this == BURNING;
    }
}