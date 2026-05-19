package org.example;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.TextInputDialog;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;

import java.util.Optional;

public class Main extends Application {

    @Override
    public void start(Stage stage) {

        Button button = new Button("Introducir texto");

        button.setOnAction(e -> {
            TextInputDialog dialog = new TextInputDialog();

            dialog.setTitle("Entrada de texto");
            dialog.setHeaderText("Escribe un mensaje");
            dialog.setContentText("Texto:");
            Optional<String> result = dialog.showAndWait();
            result.ifPresent(s -> {
            System.out.println("Texto: " + s);
            });
        });
        StackPane root = new StackPane();
        root.getChildren().add(button);

        Scene scene = new Scene(root,300,200);

        stage.setTitle("Alerta JavaFX");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}
