package com.cirilgrouptest.forestfire.config;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;

public record SimulationConfig(
    @JsonProperty("width")                  int width,
    @JsonProperty("height")                 int height,
    @JsonProperty("propagationProbability") double propagationProbability,
    @JsonProperty("initialFires")           List<int[]> initialFires
) {
    public SimulationConfig {
        if (width <= 0 || height <= 0) {
            throw new IllegalArgumentException("Les dimensions doivent être positives");
        }
        if (propagationProbability < 0.0 || propagationProbability > 1.0) {
            throw new IllegalArgumentException("La probabilité doit être entre 0 et 1");
        }
        if (initialFires == null || initialFires.isEmpty()) {
            throw new IllegalArgumentException("Au moins une case en feu est requise");
        }
        for (int[] pos : initialFires) {
            if (pos.length != 2 || pos[0] < 0 || pos[0] >= width || pos[1] < 0 || pos[1] >= height) {
                throw new IllegalArgumentException("Position invalide : " + pos[0] + ", " + pos[1]);
            }
        }
    }
}