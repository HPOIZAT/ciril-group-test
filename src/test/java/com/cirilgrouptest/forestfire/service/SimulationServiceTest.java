package com.cirilgrouptest.forestfire.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;

import org.junit.jupiter.api.Test;

import com.cirilgrouptest.forestfire.config.SimulationConfig;
import com.cirilgrouptest.forestfire.model.SimulationStep;
import com.cirilgrouptest.forestfire.model.Tree;

public class SimulationServiceTest {

    @Test
    void runWithZeroProbabilityShouldStopAfterTwoSteps() {
        SimulationConfig config = new SimulationConfig(3, 3, 0.0, List.of(new int[]{0, 0}));
        SimulationService service = new SimulationService(config);

        List<SimulationStep> steps = service.run();

        assertEquals(2, steps.size());
        assertTrue(steps.get(1).getForest().getBurningTrees().isEmpty());
    }

    @Test
    void runWithFullProbabilityShouldBurnEntireForest() {
        SimulationConfig config = new SimulationConfig(3, 3, 1.0, List.of(new int[]{0, 0}));
        SimulationService service = new SimulationService(config);

        List<SimulationStep> steps = service.run();

        assertEquals(6, steps.size());
        assertTrue(steps.get(5).getForest().getBurningTrees().isEmpty());

        for (int x = 0; x < config.width(); x++) {
            for (int y = 0; y < config.height(); y++) {
                assertEquals(Tree.ASH, steps.get(steps.size() - 1).getForest().getTree(x, y));
            }
        }
    }

    @Test
    void runShouldAlwaysTerminateWithNoBurningTreesLeft() {
        SimulationConfig config = new SimulationConfig(5, 5, 0.5, List.of(new int[]{2, 2}));
        SimulationService service = new SimulationService(config);

        List<SimulationStep> steps = service.run();

        SimulationStep lastStep = steps.get(steps.size() - 1);
        assertTrue(lastStep.getForest().getBurningTrees().isEmpty());
    }
}
