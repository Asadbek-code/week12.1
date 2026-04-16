package org.example;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;

public class SimpleCalc extends Application {
    @Override
    public void start(Stage stage){

        GridPane grid = new GridPane();
        grid.setHgap(10);
        grid.setVgap(10);
        grid.setPadding(new Insets(20));
        grid.setAlignment(Pos.CENTER);

        Label num1 = new Label("Number 1");
        Label num2 = new Label("Number 2");

        TextField number1 = new TextField();
        TextField number2 = new TextField();
        TextField result = new TextField();
        result.setEditable(false);

        grid.add(num1,0,0);
        grid.add(number1,1,0);

        grid.add(num2,0,1);
        grid.add(number2,1,1);

        Button button = new Button("Calculate");
        button.setOnAction(e -> {
            try {
                double a = Double.parseDouble(number1.getText());
                double b = Double.parseDouble(number2.getText());

                double sum = a + b;
                result.setText(String.format("Sum: %.2f", sum));
            }catch (NumberFormatException ex) {
                result.setText("Invalid input");
            }
        });
        Button button2 = new Button("Clear");
        button2.setOnAction(e -> {
            number1.clear();
            number2.clear();
            result.clear();
        });

        grid.add(button,0,2);
        grid.add(button2,1,2);
        grid.add(result,0,3,2,1);

        Scene scene = new Scene(grid,300,200);

        stage.setTitle("Simple Calculator");
        stage.setScene(scene);
        stage.show();

    }
    public static void main(String[] args) {
        launch();
    }
}
