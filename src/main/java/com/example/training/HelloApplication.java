package com.example.training;


import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.Group;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.KeyCombination;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.shape.Line;
import javafx.scene.shape.Rectangle;
import javafx.scene.text.Font;
import javafx.scene.text.Text;
import javafx.stage.Stage;
import javafx.scene.layout.BorderPane;
import java.io.IOException;

public class HelloApplication extends Application {
    @Override
    public void start(Stage stage) throws IOException {
        Group root = new Group();
        Scene scene = new Scene(root, 600, 600, Color.SKYBLUE);

        Text text = new Text();
        text.setText("Whooooa!!!");
        text.setX(50);
        text.setY(50);
        text.setFont(Font.font("Verdana", 37));
        text.setFill(Color.LIMEGREEN);

        Line line = new Line();
        line.setStartX(200);
        line.setStartY(200);
        line.setEndX(500);
        line.setEndY(200);

        Rectangle rec = new Rectangle();
        rec.setX(100);
        rec.setY(100);
        rec.setHeight(100);
        rec.setWidth(100);
        rec.setFill(Color.YELLOW);

        Circle circle = new Circle();
        circle.setCenterX(350);
        circle.setCenterY(550);
        circle.setRadius(50);
        circle.setFill(Color.RED);

        Image image = new Image("pizza.png");
        ImageView imageView = new ImageView(image);
        imageView.setX(100);
        imageView.setY(350);

        root.getChildren().add(text);
        root.getChildren().add(line);
        root.getChildren().add(rec);
        root.getChildren().add(circle);
        root.getChildren().add(imageView);
        stage.setScene(scene);
        stage.setTitle("Bismillah");
        stage.show();

    }


    public static void main(String[] args) {
        launch();
    }
}