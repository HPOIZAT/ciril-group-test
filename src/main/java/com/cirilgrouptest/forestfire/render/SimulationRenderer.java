package com.cirilgrouptest.forestfire.render;

import com.cirilgrouptest.forestfire.model.SimulationStep;
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.stage.Stage;

import java.util.List;

public class SimulationRenderer extends Application {

    private static List<SimulationStep> steps;

    private int currentStep = 0;
    private GridPane gridPane;
    private Label stepLabel;
    private int forestWidth;
    private int forestHeight;
    private double cellSize = 30;

    public static void launch(List<SimulationStep> simulationSteps) {
        steps = simulationSteps;
        Application.launch(SimulationRenderer.class);
    }

    @Override
    public void start(Stage stage) {
        SimulationStep initialStep = steps.get(0);
        forestWidth  = initialStep.getForest().getWidth();
        forestHeight = initialStep.getForest().getHeight();

        gridPane = new GridPane();
        gridPane.setHgap(1);
        gridPane.setVgap(1);

        stepLabel = new Label("Étape : " + currentStep + " / " + (steps.size() - 1));

        Button beforeButton = new Button("< Étape précédente");
        beforeButton.setDisable(true);

        Button nextButton = new Button("Étape suivante >");

        beforeButton.setOnAction(e -> {
            if (currentStep > 0) {
                currentStep--;
                renderStep(currentStep);
            }
            beforeButton.setDisable(currentStep == 0);
            nextButton.setDisable(false);
        });

        nextButton.setOnAction(e -> {
            if (currentStep < steps.size() - 1) {
                currentStep++;
                renderStep(currentStep);
            }
            beforeButton.setDisable(false);
            nextButton.setDisable(currentStep == steps.size() - 1);
        });

        HBox controls = new HBox(20, beforeButton, stepLabel, nextButton);
        controls.setAlignment(Pos.CENTER);
        controls.setPadding(new Insets(10));

        BorderPane root = new BorderPane();
        root.setCenter(gridPane);
        root.setBottom(controls);

        renderStep(0);

        Scene scene = new Scene(root, forestWidth * (cellSize + 1) + 20, forestHeight * (cellSize + 1) + 80);
        stage.setTitle("Forest Fire Simulator");
        stage.setScene(scene);
        stage.show();
    }

    private void renderStep(int stepIndex) {
        gridPane.getChildren().clear();
        stepLabel.setText("Étape : " + stepIndex + " / " + (steps.size() - 1));

        SimulationStep step = steps.get(stepIndex);

        for (int x = 0; x < forestWidth; x++) {
            for (int y = 0; y < forestHeight; y++) {
                Rectangle cell = new Rectangle(cellSize, cellSize);

                switch (step.getForest().getTree(x, y)) {
                    case BURNING:
                        cell.setFill(Color.web("#d42020"));
                        break;
                    case ASH:
                        cell.setFill(Color.web("#6d6875"));
                        break;
                    default:
                        cell.setFill(Color.web("#2d6a4f"));
                        break;
                }

                gridPane.add(cell, x, y);
            }
        }
    }
}