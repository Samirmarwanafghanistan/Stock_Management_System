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
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Stage;
import javafx.util.Duration;

import java.net.URL;
import java.util.ResourceBundle;

public class SingleAlerts implements Initializable {
    private Stage stage;
    private Parent root;
    public void setRoot(Parent root){
        this.root=root;
    }
    public void setStage(Stage stage){
        this.stage = stage;
    }
    private String headerText;
    private String contentText;
    private Image img;

    public void setHeaderText(String text){
        Header_Text.setText(text);
    }
    public void setContentText(String text){
        content_Text.setText(text);
    }
    public void setImg(Image image){
        icon_image.setImage(image);
    }
    @FXML
    private Label Header_Text;

    @FXML
    private Label content_Text;

    @FXML
    private ImageView icon_image;

    @FXML
    private AnchorPane main_form;

    @FXML
    private Button okay_btn;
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
    public void okayBtn(ActionEvent e){
        scaleTransition(root,500,1.0,1.0,0.0,0.0, a -> stage.close());
    }

    @Override
    public void initialize(URL location, ResourceBundle resources) {
             Header_Text.setText(headerText);
             content_Text.setText(contentText);
             icon_image.setImage(img);
    }
}
