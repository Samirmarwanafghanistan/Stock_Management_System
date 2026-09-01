package com.example.stockmanagemntsystem;

import javafx.animation.ParallelTransition;
import javafx.animation.ScaleTransition;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Stage;
import javafx.util.Duration;

import java.net.URL;
import java.util.ResourceBundle;

public class ConfirmationAlerts implements Initializable {
    private Stage stage;
    private Parent parent;
    public void setStage(Stage stage){
        this.stage = stage;
    }
    public void setParent(Parent parent){
        this.parent = parent;
    }
    private String getButtonResponse;

    public String getBtnMessage(){
        return getButtonResponse;
    }

    public void setMessage(String message){
        content_Text.setText(message);
    }

    @FXML
    private Label content_Text;

    @FXML
    private AnchorPane main_form;

    @FXML
    private Button no_btn;

    @FXML
    private Button okay_btn;

    @FXML
    public void btnAction(ActionEvent e){
        if(e.getSource() == okay_btn){
            getButtonResponse = "okay";
            scaleTransition(parent,500,1.0,1.0,0.0,0.0,a -> {
                stage.close();
            });
        }else if(e.getSource() == no_btn){
            getButtonResponse = "no";
            scaleTransition(parent,500,1.0,1.0,0.0,0.0,a -> {
                stage.close();
            });
        }
    }
    @FXML
    public void scaleTransition(Node node, double duration, double fromX, double fromY, double toX, double toY, EventHandler<ActionEvent> e){
        ScaleTransition scaleTransition = new ScaleTransition(Duration.millis(duration),node);
        scaleTransition.setFromX(fromX);
        scaleTransition.setFromY(fromY);
        scaleTransition.setToX(toX);
        scaleTransition.setToY(toY);
        scaleTransition.setOnFinished(e);
        scaleTransition.play();
    }
    @Override
    public void initialize(URL location, ResourceBundle resources) {

    }
}
