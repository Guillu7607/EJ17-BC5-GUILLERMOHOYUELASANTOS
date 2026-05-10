package org.example;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
public class Main extends Application {
    @Override
    public void start(Stage primaryStage) {


        Label label = new Label();
        label.setText("Texto original");

        Button button = new Button("Cambiar mensaje");

        button.setOnAction(event -> {
            label.setText("Mensaje Cambiado");
        });

        VBox vbox = new VBox(10, label, button);
        Scene scene = new Scene(vbox, 300, 250);

        primaryStage.setTitle("Validación de Formulario");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
