package com.example.stockmanagemntsystem;

import javafx.animation.ScaleTransition;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Stage;
import javafx.util.Duration;

import java.net.URL;
import java.util.ResourceBundle;

public class InputDialog implements Initializable {
    private Stage stage;
    private Parent root;
    @FXML
    private boolean condition;
    @FXML
    private String softwareLicens;

    @FXML
    private Label Header_Text;

    @FXML
    private Button cancelBtn;

    @FXML
    private Label alert;

    @FXML
    private AnchorPane main_form;

    @FXML
    private Button okay_btn;

    @FXML
    private TextField texField;
    @FXML
    public boolean reportCondition(){
      return condition;
    }
    public void setRoot(Parent root){
        this.root=root;
    }
    public void setStage(Stage stage){
        this.stage=stage;
    }
    @FXML
    public String getPassword(){
        return softwareLicens;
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
    @FXML
    public void closeBtn(){
            softwareLicens = "Close";
            scaleTransition(root, 500, 1.0, 1.0, 0.0, 0.0, e -> stage.close());
        System.out.println(softwareLicens);
    }
    @FXML
    public void okayBtn(){
        if(texField.getText().isEmpty()){
            alert.setVisible(true);
        }else{
            loadData();
            scaleTransition(root,500,1.0,1.0,0.0,0.0,e -> stage.close());
        }
    }

    @FXML
    public void loadData(){

        if(texField.getText().isEmpty()){
            softwareLicens = "Close";
        }else if(texField.getText().equals("36986789")){
            condition = true;
            softwareLicens = texField.getText();

        }else{
            condition = false;
            softwareLicens = "incorrect";
        }
    }

    @Override
    public void initialize(URL location, ResourceBundle resources) {
    }
}
