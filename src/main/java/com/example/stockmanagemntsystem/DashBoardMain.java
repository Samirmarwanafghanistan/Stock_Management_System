package com.example.stockmanagemntsystem;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.util.Objects;

public class DashBoardMain extends Application{
    public static void main(String[] args) {
        Application.launch();
    }

    @Override
    public void start(Stage stage) throws Exception {
        FXMLLoader loader = new FXMLLoader(Objects.requireNonNull(getClass().getResource("DashBoardFXML.fxml")));
        Parent root = loader.load();
        DashBoardController con = loader.getController();
        con.setStage(stage);
        Scene s = new Scene(root);
        stage.setScene(s);
        stage.show();
    }
}
