package com.cirilgrouptest.forestfire.model;

public class SimulationStep {

    private final int step;
    private final Forest forest;

    public SimulationStep(int step, Forest forest) {
        this.step = step;
        this.forest = forest;
    }

    public int  getStep() { return step; }
    public Forest getForest() { return forest; }
}