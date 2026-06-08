package com.cirilgrouptest.forestfire;

import java.util.List;

import com.cirilgrouptest.forestfire.config.ConfigLoader;
import com.cirilgrouptest.forestfire.config.SimulationConfig;
import com.cirilgrouptest.forestfire.model.SimulationStep;
import com.cirilgrouptest.forestfire.service.SimulationService;

public class Main {
    public static void main(String[] args) {
        SimulationConfig config = new ConfigLoader().load("simulationConfig.json");
        SimulationService simulationService = new SimulationService(config);

        List<SimulationStep> simulationSteps = simulationService.run();

        System.out.println("Simulation terminée en " + (simulationSteps.size() - 1) + " étapes.");
        for (SimulationStep step : simulationSteps) {
            System.out.println("--- Étape " + (step.getStep() + 1) + " ---");
            System.out.println(step.getForest());
        }
    }
}
