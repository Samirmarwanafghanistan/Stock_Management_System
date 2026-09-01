package com.example.stockmanagemntsystem;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.scene.paint.Color;
import javafx.stage.Stage;
import javafx.stage.StageStyle;

import java.io.File;
import java.io.IOException;
import java.util.Objects;

public class LoginPage extends Application {
    private double posX = 0;
    private double posY = 0;
    @Override
    public void start(Stage stage) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("StartingPageFXML.fxml"));
        Parent root = fxmlLoader.load();

        StartingPage con = fxmlLoader.getController();
        con.setStage(stage);

        root.setOnMousePressed(e -> {
            posX = e.getSceneX();
            posY = e.getSceneY();
        });
        root.setOnMouseDragged(e -> {
            stage.setX(e.getScreenX() - posX);
            stage.setY(e.getScreenY() - posY);
        });

        Scene scene = new Scene(root);
        scene.setFill(Color.TRANSPARENT);


        Image img = new Image(Objects.requireNonNull(getClass().getResourceAsStream("icon.png")));
        stage.getIcons().add(img);

        stage.initStyle(StageStyle.TRANSPARENT);
        stage.setScene(scene);
        createProjectPath();
        stage.show();
    }
    public static void createProjectPath(){
        String userHome = System.getProperty("user.home");
        String createFolder = "D:\\StockManagementSystem\\Database";
        String createFolder1 = "D:\\StockManagementSystem\\BarCode";
        String createFolder2 = "D:\\StockManagementSystem\\EmployeeBarCode";
        File path = new File(createFolder);
        File path1 = new File(createFolder1);
        File path2 = new File(createFolder2);
        if (!path.exists() || !path1.exists() || !path2.exists()) {
            path.mkdirs();
            path1.mkdir();
            path2.mkdir();
            DatabaseFiles.connectRDBM();
        }
    }


    public static void main(String[] args) {
        Application.launch();
    }
}