package com.example.training;


import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.Group;
import javafx.scene.image.Image;
import javafx.scene.input.KeyCombination;
import javafx.scene.paint.Color;
import javafx.scene.text.Text;
import javafx.stage.Stage;
import javafx.scene.layout.BorderPane;
import java.io.IOException;

public class HelloApplication extends Application {
    @Override
    public void start(Stage stage) throws IOException {
        Group root = new Group();
        Scene scene = new Scene(root, 600, 600, Color.GRAY);

        Text text = new Text();
        text.setText("Whooooa!!!");
        text.setX(50);
        text.setY(50);

        root.getChildren().add(text);
        stage.setScene(scene);
        stage.setTitle("Bismillah");
        stage.show();

    }


    public static void main(String[] args) {
        launch();
    }
}