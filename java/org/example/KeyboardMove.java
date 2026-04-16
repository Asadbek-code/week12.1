package org.example;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.TextField;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.stage.Stage;

public class KeyboardMove extends Application {

    @Override
    public void start(Stage stage) {
        Pane pane = new Pane();
        pane.setPrefSize(500, 400);

        Rectangle rectangle = new Rectangle(60, 40);
        rectangle.setFill(Color.BLUE);
        rectangle.setX(220);
        rectangle.setY(180);

        TextField positionField = new TextField("X: 220 Y: 180");
        positionField.setEditable(false);

        pane.getChildren().add(rectangle);

        BorderPane root = new BorderPane();
        root.setCenter(pane);
        root.setBottom(positionField);

        Scene scene = new Scene(root, 500, 430);

        scene.setOnKeyPressed(e -> {
            switch (e.getCode()) {
                case UP:
                    rectangle.setY(rectangle.getY() - 10);
                    break;

                case DOWN:
                    rectangle.setY(rectangle.getY() + 10);
                    break;

                case LEFT:
                    rectangle.setX(rectangle.getX() - 10);
                    break;

                case RIGHT:
                    rectangle.setX(rectangle.getX() + 10);
                    break;
            }

            if (rectangle.getX() < 0) {
                rectangle.setX(0);
            }
            if (rectangle.getX() > 440) {
                rectangle.setX(440);
            }

            if (rectangle.getY() < 0) {
                rectangle.setY(0);
            }
            if (rectangle.getY() > 360) {
                rectangle.setY(360);
            }

            positionField.setText(
                    "X: " + (int) rectangle.getX() + " Y: " + (int) rectangle.getY()
            );
        });

        scene.getRoot().requestFocus();

        stage.setTitle("Keyboard Move");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}