package com.farid;

import javafx.stage.Stage;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;

public class App extends Application {

    @Override
    public void start(Stage stage) {
        // celsiusConverter(stage);
        // buttonCounter(stage);

    }

    public static void main(String[] args) {
        launch(args);
    }

    public void buttonCounter(Stage stage) {

        final int[] counter = { 0 };

        Label countLabel = new Label("Count: " + 0);

        Button clickButton = new Button("Click Me");

        clickButton.setOnAction(event -> {
            counter[0]++;
            countLabel.setText("Count: " + counter[0]);
        });

        VBox root = new VBox(10);
        root.getChildren().addAll(countLabel, clickButton);

        Scene scene = new Scene(root, 200, 300);

        stage.setTitle("Counter");

        stage.setScene(scene);

        stage.show();
    }

    public void celsiusConverter(Stage stage) {
        Label fahrenheitOutput = new Label();

        TextField celsiusInput = new TextField();
        celsiusInput.setPromptText("Enter Celsius");

        VBox root = new VBox(10);
        root.getChildren().addAll(celsiusInput, fahrenheitOutput);

        Scene scene = new Scene(root, 400, 200);

        celsiusInput.textProperty().addListener((observable, oldValue, newValue) -> {
            try {
                double celsius = Double.parseDouble(newValue);
                double fahrenheit = celsius * 9 / 5 + 32;

                fahrenheitOutput.setText(String.format("%.2f °F", fahrenheit));

            } catch (NumberFormatException e) {
                fahrenheitOutput.setText("Enter a valid number");
            }
        });

        stage.setTitle("JavaFX Practice");
        stage.setScene(scene);
        stage.show();
    }
}