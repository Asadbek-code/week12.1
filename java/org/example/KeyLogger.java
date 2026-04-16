package org.example;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class KeyLogger extends Application {
    @Override
    public void start(Stage stage){
        TextField input = new TextField();

        TextArea login = new TextArea();
        login.setEditable(false);
        login.setPrefRowCount(5);

        input.setOnKeyPressed(e -> {
            login.appendText(
                    "PRESSED | Code: " + e.getCode() +
                            " | Shift: " + e.isShiftDown() +
                            " | Ctrl: " + e.isControlDown() + "\n");
        });

        input.setOnKeyReleased(e -> {
            login.appendText("RELEASED | Code: " + e.getCode() + "\n");
        });

        input.setOnKeyTyped(e -> {
            login.appendText("TYPED | Char: " + e.getCharacter() + "\n");
        });

        Button clear = new Button("Clear Log");
        clear.setOnAction(e -> {
            login.clear();
        });

        VBox root = new VBox(10);
        root.setPadding(new Insets(20));

        root.getChildren().addAll(input, login, clear);

        Scene scene = new Scene(root, 420, 320);

        stage.setTitle("Key Event Logger");
        stage.setScene(scene);
        stage.show();
    }
}
