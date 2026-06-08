package com.cirilgrouptest.forestfire.config;

import java.io.IOException;
import java.io.InputStream;

import com.fasterxml.jackson.databind.ObjectMapper;

public class ConfigLoader {

    private final ObjectMapper mapper = new ObjectMapper();

    public SimulationConfig load(String resourcePath) {
        try (InputStream configFile = getClass().getClassLoader().getResourceAsStream(resourcePath)) {
            if (configFile == null)
                throw new IllegalArgumentException(
                    "Fichier de config introuvable"
                );
            return mapper.readValue(configFile, SimulationConfig.class);
        } catch (IOException e) {
            throw new RuntimeException("Erreur lecture config", e);
        }
    }
}