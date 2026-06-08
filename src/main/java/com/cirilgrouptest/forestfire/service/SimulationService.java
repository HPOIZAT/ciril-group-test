package com.cirilgrouptest.forestfire.service;

import java.util.ArrayList;
import java.util.List;

import com.cirilgrouptest.forestfire.config.SimulationConfig;
import com.cirilgrouptest.forestfire.model.Forest;
import com.cirilgrouptest.forestfire.model.SimulationStep;
import com.cirilgrouptest.forestfire.model.Tree;

public class SimulationService {
    private final int forestWidth;
    private final int forestHeight;
    private final double propagationProbability;
    private final List<int[]> initialFires;

    public SimulationService(SimulationConfig config) {
        this.forestWidth = config.width();
        this.forestHeight = config.height();
        this.propagationProbability = config.propagationProbability();
        this.initialFires = config.initialFires();
    }

    public List<SimulationStep> run() {
        Forest forest = initForest();
        List<SimulationStep> simulationSteps = new ArrayList<>();
        int step = 0;

        simulationSteps.add(new SimulationStep(step, forest));

        while (!forest.getBurningTrees().isEmpty()) {
            forest = computeNextStep(forest);
            step++;
            simulationSteps.add(new SimulationStep(step, forest));
        }

        return simulationSteps;
    }

    private Forest computeNextStep(Forest currentForest) {
        Forest next = new Forest(currentForest.getWidth(), currentForest.getHeight());

        for (int x = 0; x < currentForest.getWidth(); x++) {
            for (int y = 0; y < currentForest.getHeight(); y++) {
                next.setTree(x, y, computeTreeStatus(currentForest, x, y));
            }
        }

        return next;
    }

    private Tree computeTreeStatus(Forest currentForest, int x, int y) {
        Tree current = currentForest.getTree(x, y);

        if (current.isBurning()) {
            return Tree.ASH;
        }

        if (current.canBurn()) {
            for (int[] adjacent : currentForest.getAdjacentTrees(x, y)) {
                if (currentForest.getTree(adjacent[0], adjacent[1]).isBurning() && Math.random() < propagationProbability) {
                    return Tree.BURNING;
                }
            }
        }

        return current;
    }

    private Forest initForest() {
        Forest forest = new Forest(this.forestWidth, this.forestHeight);
        for (int[] coords : this.initialFires) {
            forest.setTree(coords[0], coords[1], Tree.BURNING);
        }
        return forest;
    }
}
