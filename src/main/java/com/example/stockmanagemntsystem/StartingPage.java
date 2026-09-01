package com.example.stockmanagemntsystem;

import javafx.animation.*;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ProgressIndicator;
import javafx.scene.image.Image;
import javafx.scene.layout.AnchorPane;
import javafx.scene.paint.Color;
import javafx.stage.Stage;
import javafx.stage.StageStyle;
import javafx.util.Duration;

import java.io.IOException;
import java.net.URL;
import java.util.Objects;
import java.util.ResourceBundle;

public class StartingPage implements Initializable {
    private Stage stage;
    private Stage stage1;
    public void setStage(Stage stage){
        this.stage = stage;
    }
    @FXML
    private Button closeBtn;

    @FXML
    private Label durationLabel;

    @FXML
    private AnchorPane main_form;
    @FXML
    public void closeBtn(ActionEvent e){
        stage.close();
    }
    private int num;
    private double posX;
    private double posY;
    private boolean flag = false;
    private Timeline time;
    @FXML
    public void setLabelDuration(){

        time = new Timeline(new KeyFrame(Duration.millis(200),event -> {
            num += 5;
            durationLabel.setText(num + " %");
            if(num == 100) {
                flag = true;
            }
            if(flag){
                try{
                    stage.hide();

                    stage1 = new Stage(StageStyle.TRANSPARENT);
                    FXMLLoader loader = new FXMLLoader(getClass().getResource("hello-view.fxml"));
                    Parent root1 = loader.load();

                    LoginPageController con = loader.getController();
                    con.setStage(stage1);

                    Scene s = new Scene(root1);

                    root1.setOnMousePressed(e -> {
                        posX = e.getSceneX();
                        posY = e.getSceneY();
                    });
                    root1.setOnMouseDragged(e -> {
                        stage1.setX(e.getScreenX() - posX);
                        stage1.setY(e.getScreenY() - posY);
                    });

                    Image img = new Image(Objects.requireNonNull(getClass().getResourceAsStream("icon.png")));
                    stage1.getIcons().add(img);

                    //new animatefx.animation.FadeIn(root1).play();
                    s.setFill(Color.TRANSPARENT);
                    stage1.setScene(s);
                    root1.setScaleX(0.0);
                    root1.setScaleY(0.0);
                    stage1.show();
                    scaleTransition(root1,1000,0.0,0.0,1.0,1.0, null);

                }catch(IOException e){
                    e.printStackTrace();
                }
            }
        }));
        time.setCycleCount(20);
        time.play();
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
         setLabelDuration();
    }
}
