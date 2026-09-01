package com.example.stockmanagemntsystem;

import javafx.animation.*;
import javafx.beans.value.ChangeListener;
import javafx.beans.value.ObservableValue;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.effect.DropShadow;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.AnchorPane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.stage.FileChooser;
import javafx.stage.Modality;
import javafx.stage.Stage;
import javafx.stage.StageStyle;
import javafx.util.Duration;

import java.io.File;
import java.io.IOException;
import java.net.URL;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.*;

public class LoginPageController implements Initializable {
    private Stage stage;
    private String softwareLicense;
    private boolean condition;
    private  double posX;
    private  double posY;
    private Connection con;
    private Statement st;
    private PreparedStatement pref;
    private ResultSet re;
    private  String imagePath;
    public void setStage(Stage stage){
        this.stage = stage;
    }

    private final Image information = new Image(Objects.requireNonNull(getClass().getResourceAsStream("information.png")),44,42,false,true);
    private final Image warning = new Image(Objects.requireNonNull(getClass().getResourceAsStream("warning.png")),44,42,false,true);
    private final Image error = new Image(Objects.requireNonNull(getClass().getResourceAsStream("error.png")),44,42,false,true);
    private final Image question = new Image(Objects.requireNonNull(getClass().getResourceAsStream("quetion.png")),44,42,false,true);
    private final Image sucess = new Image(Objects.requireNonNull(getClass().getResourceAsStream("Success1.png")),44,42,false,true);
    @FXML
    private ProgressIndicator ComplitionProgress_form;
    @FXML
    private AnchorPane IconPane;
    @FXML
    private AnchorPane IconPane1;
    @FXML
    private Button ImportImg_Btn;
    @FXML
    private ComboBox<String>accept_accountType;
    @FXML
    private TextField accept_answer;
    @FXML
    private TextField accept_password;
    @FXML
    private TextField accept_username;
    @FXML
    private Button acceptforgot_info;
    @FXML
    private Button changePassword;
    @FXML
    private AnchorPane changepassword_form;
    @FXML
    private Button close;
    @FXML
    private Button close1;
    @FXML
    private Button gotToForgot_passwordinfo;
    @FXML
    private TextField comfirmnew_Password;
    @FXML
    private AnchorPane completion_form;
    @FXML
    private Circle complition_circle;
    @FXML
    private ProgressBar complition_progress;
    @FXML
    private AnchorPane confirmInfo_form;
    @FXML
    private Circle fogotPassInfo_circle;
    @FXML
    private AnchorPane forgotInfo_form;
    @FXML
    private ProgressBar forgotInfor_progress;
    @FXML
    private AnchorPane forgotPassinfo_form;
    @FXML
    private TextField forgot_answerq;
    @FXML
    private ComboBox<String> forhotchoose_question;
    @FXML
    private Button generalInfo_next;
    @FXML
    private AnchorPane general_info;
    @FXML
    private ProgressBar genralInfo_progress;
    @FXML
    private Circle geranlInfo_circle;
    @FXML
    private Button gotToLoingPage_Btn;
    @FXML
    private Hyperlink gotToLoing_changePass;
    @FXML
    private Button gotTo_generalInfo;
    @FXML
    private Hyperlink gotTo_login;
    @FXML
    private TextField infor_username;
    @FXML
    private Button login_btn;
    @FXML
    private Label linkLabel;
    @FXML
    private CheckBox login_checkbox;
    @FXML
    private Hyperlink login_forgotPassword;
    @FXML
    private AnchorPane login_form;
    @FXML
    private AnchorPane complete_form;
    @FXML
    private TextField login_tpassword;
    @FXML
    private TextField login_username;
    @FXML
    private ComboBox<String> loginchoosaccount_box;
    @FXML
    private PasswordField loing_password;
    @FXML
    private Button minimize;
    @FXML
    private Button minimize1;
    @FXML
    private TextField newAccount_answer;
    @FXML
    private ImageView newAccount_img;
    @FXML
    private ComboBox<String> newAccount_question;
    @FXML
    private ComboBox<String> newAccount_typeBox;
    @FXML
    private TextField newPassword;
    @FXML
    private Button nextConfirm_Data;
    @FXML
    private Button nextForgotInfo;
    @FXML
    private CheckBox showPassword_check;
    @FXML
    private TextField sigin_tpassword;
    @FXML
    private TextField signIn_username;
    @FXML
    private AnchorPane sign_in;
    @FXML
    private AnchorPane sign_up;
    @FXML
    private Hyperlink signin_link;
    @FXML
    private PasswordField signin_password;
    @FXML
    private Hyperlink signup_link;
    @FXML
    private Hyperlink signup_link1;
    @FXML
    private Hyperlink signup_link11;
    @FXML
    public void scaleTransition(Node node, double duration, double fromX, double fromY, double toX, double toY,EventHandler<ActionEvent> e){
        ScaleTransition scaleTransition = new ScaleTransition(Duration.millis(duration),node);
        scaleTransition.setFromX(fromX);
        scaleTransition.setFromY(fromY);
        scaleTransition.setToX(toX);
        scaleTransition.setToY(toY);
        scaleTransition.setOnFinished(e);
        scaleTransition.play();
    }
    @FXML
    public void loadAlert(String headerText, String contentText, Image img){
        try {
            Stage stage = new Stage();
            stage.initModality(Modality.APPLICATION_MODAL);
            stage.initStyle(StageStyle.TRANSPARENT);

            FXMLLoader loader = new FXMLLoader(getClass().getResource("SingleAlertFXML.fxml"));
            Parent root = loader.load();

            SingleAlerts alerts = loader.getController();
            alerts.setRoot(root);
            alerts.setStage(stage);
            alerts.setHeaderText(headerText);
            alerts.setContentText(contentText);
            alerts.setImg(img);

            Scene s = new Scene(root);
            s.setFill(Color.TRANSPARENT);
            stage.setScene(s);

            Image image = new Image(Objects.requireNonNull(getClass().getResourceAsStream("icon.png")));
            stage.getIcons().add(image);

            root.setOnMousePressed(e -> {
                posX = e.getSceneX();
                posY = e.getSceneY();
            });
            root.setOnMouseDragged(e -> {
                stage.setX(e.getScreenX() - posX);
                stage.setY(e.getScreenY() - posY);
            });
            scaleTransition(root,500,0,0,1,1, null);
            stage.showAndWait();

        }catch (IOException e){
            e.printStackTrace();
        }
    }
    @FXML
    public void loadInputDialog(){
        try {
            Stage stage1 = new Stage();
            stage1.initModality(Modality.APPLICATION_MODAL);
            stage1.initStyle(StageStyle.TRANSPARENT);
            FXMLLoader loader = new FXMLLoader(getClass().getResource("InputDialogFXM.fxml"));
            Parent root = loader.load();
            InputDialog dialog = loader.getController();
            dialog.setStage(stage1);
            dialog.setRoot(root);

            Scene s = new Scene(root);
            s.setFill(Color.TRANSPARENT);
            stage1.setScene(s);

            Image image = new Image(Objects.requireNonNull(getClass().getResourceAsStream("icon.png")));
            stage1.getIcons().add(image);

            root.setOnMousePressed(e -> {
                posX = e.getSceneX();
                posY = e.getSceneY();
            });
            root.setOnMouseDragged(e -> {
                stage1.setX(e.getScreenX() - posX);
                stage1.setY(e.getScreenY() - posY);
            });

            scaleTransition(root,500,0,0,1,1, null);
            stage1.showAndWait();

            softwareLicense = dialog.getPassword();
            condition = dialog.reportCondition();

            //return licenseCode;
        }catch (IOException e){
            e.printStackTrace();
        }
        //return null;
    }
    @FXML
    public void acceptGeneralInfo(){
        con = DatabaseFiles.connectRDBM();
        String checkDuplicateUserName = "SELECT * FROM Users WHERE UserName = '" +signIn_username.getText() +"'";
        try {
            if (signIn_username.getText().isEmpty()
                    || newAccount_typeBox.getSelectionModel().isEmpty()
                    || signin_password.getText().isEmpty()
                    || imagePath.equals("") || imagePath == null) {
                loadAlert("پیام خطا", "لطفا نام کاربر، رمز عبور, نوع اکونت و تصویر را مشخص کنید.", error);
            } else {
                pref = con.prepareStatement(checkDuplicateUserName);
                re = pref.executeQuery();
                if(re.next()){
                    loadAlert("پیام خطا","نام کاربری شما وارد کردید قبلا موجود میباشند!",error);
                }else {
                    if (Objects.equals(newAccount_typeBox.getSelectionModel().getSelectedItem(), "مدیر")) {
                        loadInputDialog();
                        if(condition){
                            slowActions(genralInfo_progress);
                            scaleTransition(general_info, 500, 1.0, 1.0, 0.0, 0.0,
                                    e -> {
                                        general_info.setVisible(false);
                                        general_info.setScaleX(1.0);
                                        general_info.setScaleY(1.0);

                                        forgotPassinfo_form.setVisible(true);
                                        forgotPassinfo_form.setScaleX(0.0);
                                        forgotPassinfo_form.setScaleY(0.0);
                                        scaleTransition(forgotPassinfo_form, 500, 0.0, 0.0, 1.0, 1.0, a -> forgotPassinfo_form.setVisible(true));
                                    });
                        }else if(!condition && !softwareLicense.equals("Close") && softwareLicense.equals("incorrect")){
                            loadAlert("پیام خطا","لایسننس نمبر سافتویر اشتباه میباشند!",error);
                        }
                    } else {
                        slowActions(genralInfo_progress);
                        scaleTransition(general_info, 500, 1.0, 1.0, 0.0, 0.0,
                                e -> {
                                    general_info.setVisible(false);
                                    general_info.setScaleX(1.0);
                                    general_info.setScaleY(1.0);

                                    forgotPassinfo_form.setVisible(true);
                                    forgotPassinfo_form.setScaleX(0.0);
                                    forgotPassinfo_form.setScaleY(0.0);
                                    scaleTransition(forgotPassinfo_form, 500, 0.0, 0.0, 1.0, 1.0, a -> forgotPassinfo_form.setVisible(true));
                                });
                    }
                }
            }

        }catch (Exception e){
            e.printStackTrace();
        }finally {
            try{
                pref.close();
                re.close();
                con.close();
            }catch (Exception e){
                e.printStackTrace();
            }
        }
    }
    @FXML
    public void goToGeneralInfo(){
        slowBackAction(genralInfo_progress);
        scaleTransition(forgotPassinfo_form,500,1.0,1.0,0.0,0.0,
                e -> {

                    forgotPassinfo_form.setVisible(false);
                    forgotPassinfo_form.setScaleX(1.0);
                    forgotPassinfo_form.setScaleY(1.0);

                    general_info.setVisible(true);
                    general_info.setScaleX(0.0);
                    general_info.setScaleY(0.0);
                    scaleTransition(general_info,500,0.0,0.0,1.0,1.0, a -> general_info.setVisible(true));
        });
    }
    @FXML
    public void gotToApproveInfo(){
        if(newAccount_question.getSelectionModel().isEmpty() || newAccount_answer.getText().isEmpty()){
            loadAlert("پیام خطا","لطفا اول سوال را انتخاب و بعد جواب بدهید.",error);
        }else{
            slowActions(forgotInfor_progress);
            scaleTransition(forgotPassinfo_form, 500,1.0,1.0,0.0,0.0,e -> {
                forgotPassinfo_form.setVisible(false);
                forgotPassinfo_form.setScaleX(1.0);
                forgotPassinfo_form.setScaleY(1.0);

                confirmInfo_form.setVisible(true);
                confirmInfo_form.setScaleX(0.0);
                confirmInfo_form.setScaleY(0.0);

                scaleTransition(confirmInfo_form,500,0.0,0.0,1.0,1.0,a -> confirmInfo_form.setVisible(true));

            });
        }
    }
    @FXML
    public void goToForgotInfo(){
        slowBackAction(forgotInfor_progress);
        scaleTransition(confirmInfo_form,500,1.0,1.0,0.0,0.0,
                e -> {
                    confirmInfo_form.setVisible(false);
                    confirmInfo_form.setScaleX(1.0);
                    confirmInfo_form.setScaleY(1.0);

                    forgotPassinfo_form.setVisible(true);
                    forgotPassinfo_form.setScaleX(0.0);
                    forgotPassinfo_form.setScaleY(0.0);
                    scaleTransition(forgotPassinfo_form,500,0.0,0.0,1.0,1.0, a -> forgotPassinfo_form.setVisible(true));
                });
    }
    @FXML
    public void slowActions(ProgressBar indicator){
        Timeline timeline = new Timeline( new KeyFrame(Duration.millis(100),e -> {
            indicator.setProgress(indicator.getProgress()+0.2);
        }));
        timeline.setCycleCount(5);
        timeline.play();
    }
    @FXML
    public void slowBackAction(ProgressBar bar){
        bar.setProgress(1.0);
        Timeline timeline = new Timeline( new KeyFrame(Duration.millis(100),e -> {
            bar.setProgress(bar.getProgress()-0.2);
        }));
        timeline.setCycleCount(5);
        timeline.play();
    }
    @FXML
    public void approveData(){
        con = DatabaseFiles.connectRDBM();
        String addData = "INSERT INTO Users (UserName, UserPassword, AccountType, Question, Answer, Approved, Status, DateCreated,Image) VALUES(?,?,?,?,?,?,?,?,?)";
        String checkAccountType = newAccount_typeBox.getSelectionModel().getSelectedItem();
        String approved = (checkAccountType.equals("مدیر")) ? "بلی" : "نخیر";
        String status = (checkAccountType.equals("مدیر")) ? "فعال" : "غیر فعال";

        try{
            pref = con.prepareStatement(addData);
            pref.setString(1, signIn_username.getText());
            pref.setString(2, signin_password.getText());
            pref.setString(3, newAccount_typeBox.getSelectionModel().getSelectedItem());
            pref.setString(4, newAccount_question.getSelectionModel().getSelectedItem());
            pref.setString(5, newAccount_answer.getText());
            pref.setString(6, approved);
            pref.setString(7, status);

            Date date = new Date();
            java.sql.Date sqlDate = new java.sql.Date(date.getTime());
            pref.setString(8, String.valueOf(sqlDate));

            imagePath = imagePath.replace("\\", "\\\\");
            pref.setString(9, imagePath);

            pref.executeUpdate();

            slowActions(complition_progress);
            signin_link.setVisible(false);
            linkLabel.setVisible(false);
            scaleTransition(confirmInfo_form,500,1.0,1.0,0.0,0.0, e -> {
                confirmInfo_form.setVisible(false);
                confirmInfo_form.setScaleX(1.0);
                confirmInfo_form.setScaleY(1.0);

                completion_form.setScaleX(0.0);
                completion_form.setScaleY(0.0);
                completion_form.setVisible(true);
                scaleTransition(completion_form,500,0.0,0.0,1.0,1.0,a -> {
                    ComplitionProgress_form.setVisible(false);
                    complete_form.setScaleX(0.0);
                    complete_form.setScaleY(0.0);
                    complete_form.setVisible(true);
                    scaleTransition(complete_form,500,0.0,0.0,1.0,1.0, b -> ComplitionProgress_form.setVisible(false));
                });
            });


        }catch(Exception e){
            e.printStackTrace();
        }finally {
            try{
                pref.close();
                con.close();
            }catch(Exception e){
                e.printStackTrace();
            }
        }
    }
    @FXML
    public void afterCreateAccount(){
        clearSelectionToLogin();
        login_form.setVisible(true);
        fadeTransitions(1000,sign_up,1.0,0.0,a -> {
            sign_in.setVisible(true);
            sign_in.setOpacity(0.0);
            fadeTransitions(1000,sign_in,0.0,1.0,b -> {
                sign_up.setVisible(false);
            });
        });
        general_info.setVisible(true);
    }
    @FXML
    public void importLoginImage(){
        FileChooser file = new FileChooser();
        file.getExtensionFilters().addAll(new FileChooser.ExtensionFilter("Only JPG/PNG Images", "*.jpg","*.png"));

        File f = file.showOpenDialog(stage);
        if(f != null){
            imagePath = f.getAbsolutePath();
            Image img = new Image(imagePath, 126, 150, false,true);
            newAccount_img.setImage(img);
        }else{
            imagePath = null;
        }
    }
    private String approve;
    private String status;
    @FXML
    public void loginBtn(){
        con = DatabaseFiles.connectRDBM();
        Connection con1 = DatabaseFiles.connectRDBM();
        Connection con2 = DatabaseFiles.connectRDBM();
        String checkData = "SELECT * FROM Users WHERE UserName = ? AND UserPassword = ? AND AccountType = ?";
        String checkData1= "SELECT * FROM Users WHERE UserName = ? AND UserPassword = ?";
        String checkAccount = "SELECT * FROM Users WHERE UserName = ? AND AccountType = ?";
        try{
            if(login_username.getText().isEmpty() || loginchoosaccount_box.getSelectionModel().isEmpty() || loing_password.getText().isEmpty()){
                loadAlert("پیام خطا", "لطفا نام کاربر، رمز عبور و نوع اکونت را وارد کنید.", error);
            }else{
                pref = con.prepareStatement(checkData);
                pref.setString(1, login_username.getText());
                pref.setString(2, loing_password.getText());
                pref.setString(3, loginchoosaccount_box.getSelectionModel().getSelectedItem());
                re = pref.executeQuery();

                PreparedStatement pref1 = con1.prepareStatement(checkAccount);
                pref1.setString(1, login_username.getText());
                pref1.setString(2, loginchoosaccount_box.getSelectionModel().getSelectedItem());
                ResultSet re1 = pref1.executeQuery();

                PreparedStatement pref2 = con1.prepareStatement(checkData1);
                pref2.setString(1, login_username.getText());
                pref2.setString(2, loing_password.getText());
                ResultSet re2 = pref1.executeQuery();

                if(re.next()){
                    approve = re.getString("Approved");
                    status = re.getString("Status");
                    if (!approve.equals("بلی") && !status.equals("فعال")){
                        loadAlert("پیام معلوماتی", "حساب کاربری شما توسط مدیر تاید و فعال نگردیده!", information);
                    } else if(approve.equals("بلی") && status.equals("فعال")){
                        loadAlert("پیام کامیابی", "معلومات امنیتی شما کاملا درست می باشند.", sucess);
                        stage.hide();
                       /* Stage dashStage = new Stage();
                        FXMLLoader loader = new FXMLLoader(getClass().getResource("DashBoardFXML.fxml"));
                        Parent root = loader.load();

                        DashBoardController controller = loader.getController();
                        controller.setStage(dashStage);

                        Scene s = new Scene(root);
                        dashStage.setScene(s);

                        Image img = new Image(Objects.requireNonNull(getClass().getResourceAsStream("icon.png")));
                        dashStage.getIcons().add(img);
                        dashStage.show();*/
                    }
                }else {
                    if(!re1.next()){
                        loadAlert("پیام معلوماتی","نام کاربری و رمز عبور با این نوع اکونت موجود نیست با اکونت مدیر/کاربر امتحان کنید!",information);
                    }else {
                        loadAlert("پیام خطا", "نام کاربری، رمز عبور و یا نوع اکونت اشتباه می باشند!", error);
                    }
                }
                pref.close();
                pref1.close();
                re.close();
                re1.close();
            }
        }catch(Exception e){
            e.printStackTrace();
        }finally {
            try{
                con.close();
            }catch(Exception e){
                e.printStackTrace();
            }
        }
    }
    @FXML
    public void acceptForgotInfo(){
        con = DatabaseFiles.connectRDBM();
        String checkData = "SELECT * From Users WHERE UserName = ? AND Question = ? AND Answer = ?";
        try{
            pref = con.prepareStatement(checkData);
            pref.setString(1, infor_username.getText());
            pref.setString(2, forhotchoose_question.getSelectionModel().getSelectedItem());
            pref.setString(3, forgot_answerq.getText());
            re = pref.executeQuery();
            if(infor_username.getText().isEmpty() || forhotchoose_question.getSelectionModel().isEmpty() || forgot_answerq.getText().isEmpty()){
                loadAlert("پیام خطا","نام کاربر و سوال را مشخص کرده و بعداَن جواب بدهید!",error);
            }else{
                if(re.next()){
                        fadeTransitions(500,forgotInfo_form,1.0,0.0, e-> {
                            changepassword_form.setOpacity(0.0);
                            changepassword_form.setVisible(true);
                            fadeTransitions(500,changepassword_form,0.0,1.0, a -> {
                                //infor_username.clear();
                                forhotchoose_question.getSelectionModel().clearSelection();
                                forgot_answerq.clear();
                            });
                            forgotInfo_form.setVisible(false);
                            forgotInfo_form.setOpacity(1.0);
                        });
                }else{
                    loadAlert("پیام خطا","معلومات فراموشی رمز عبور و یا نام کاربر اشتباه میباشند!",error);
                }
            }

        }catch (Exception e){
            e.printStackTrace();
        }finally {
            try{
                pref.close();
                re.close();
                con.close();
            }catch (Exception e){
                e.printStackTrace();
            }
        }
    }
    @FXML
    public void upatePassword(){
        con = DatabaseFiles.connectRDBM();
        String updatePassword = "UPDATE Users SET UserPassword = ?  WHERE UserName = ?";
        try{
            pref = con.prepareStatement(updatePassword);
            pref.setString(1, newPassword.getText());
            pref.setString(2, infor_username.getText());
            if(newPassword.getText().isEmpty() || comfirmnew_Password.getText().isEmpty()){
                loadAlert("پیام خطا","لطفا رمز عبور جدید را وارد و تایید کنید!",error);
            }else{
                if(!newPassword.getText().equals(comfirmnew_Password.getText())){
                    loadAlert("پیام خطا","رمز عبور جدید با تاییدی ان یکسان نیست!",error);
                }else{
                    pref.executeUpdate();

                    loadAlert("پیام کامیابی","رمز عبور شما به کامیابی تغیر کرد!",sucess);

                    fadeTransitions(500,changepassword_form,1.0,0.0,e -> {
                        changepassword_form.setVisible(false);
                        changepassword_form.setOpacity(1.0);

                        login_form.setOpacity(0.0);
                        login_form.setVisible(true);
                        fadeTransitions(500,login_form,0.0,1.0, a -> clearSelectionToLogin());
                    });
                }
            }

        }catch (Exception e){
            e.printStackTrace();
        }
    }
    @FXML
    public void closeForm(ActionEvent e){
        stage.close();
    }
    @FXML
    public void minimizeForm(ActionEvent e){
        stage.setIconified(true);
    }
    @FXML
    public void animateIcon(Node node){
        TranslateTransition trans = new TranslateTransition(Duration.millis(1000),node);
        trans.setByY(20);
        trans.setCycleCount(Animation.INDEFINITE);
        trans.setAutoReverse(true);
        trans.play();
    }
    @FXML
    public void fadeTransitions(double milisecond, Node node, double fromValue, double toValue, EventHandler<ActionEvent> action){
        FadeTransition f1 = new FadeTransition(Duration.millis(milisecond),node);
        f1.setFromValue(fromValue);
        f1.setToValue(toValue);
        f1.setOnFinished(action);
        f1.play();
    }
    @FXML
    public void clearSelectionToNewAccount(){
          signIn_username.clear();
          newAccount_typeBox.getSelectionModel().clearSelection();
          signin_password.clear();
          imagePath = null;
          newAccount_img.setImage(null);
          newAccount_typeBox.getSelectionModel().clearSelection();
          newAccount_answer.clear();
          accept_username.clear();
          accept_accountType.getSelectionModel().clearSelection();

          accept_password.clear();
          accept_answer.clear();
          complete_form.setVisible(false);
          ComplitionProgress_form.setVisible(true);

         genralInfo_progress.setProgress(0.0);
         forgotInfor_progress.setProgress(0.0);
         complition_progress.setProgress(0.0);
    }
    @FXML
    public void clearSelectionToLogin(){
        login_username.clear();
        loing_password.clear();
        loginchoosaccount_box.getSelectionModel().clearSelection();
        infor_username.clear();
        forhotchoose_question.getSelectionModel().clearSelection();
        forgot_answerq.clear();
        newPassword.clear();
        comfirmnew_Password.clear();

    }
    @FXML
    public void switchForm(ActionEvent e){
        if(e.getSource() == signup_link || e.getSource() == signup_link1 || e.getSource() == signup_link11 || e.getSource() == gotToLoingPage_Btn){
            clearSelectionToNewAccount();

            signin_link.setVisible(true);
            linkLabel.setVisible(true);
            forgotPassinfo_form.setVisible(false);
            confirmInfo_form.setVisible(false);
            completion_form.setVisible(false);
            general_info.setVisible(true);


            fadeTransitions(1000,sign_in,1.0,0.0,a -> {
                sign_up.setVisible(true);
                sign_up.setOpacity(0.0);
                fadeTransitions(1000,sign_up,0.0,1.0,b -> {
                    sign_in.setVisible(false);
                });
            });
        }else if(e.getSource() == signin_link){
            clearSelectionToLogin();

            login_form.setOpacity(1.0);
            login_form.setVisible(true);
            changepassword_form.setVisible(false);
            forgotInfo_form.setVisible(false);

            fadeTransitions(1000,sign_up,1.0,0.0,a -> {
                sign_in.setVisible(true);
                sign_in.setOpacity(0.0);
                fadeTransitions(1000,sign_in,0.0,1.0,b -> {
                    sign_up.setVisible(false);
                });
            });
            general_info.setVisible(true);
        }
    }
    @FXML
    public void switchForgotPassform(ActionEvent e){
        if(e.getSource() == login_forgotPassword){
            fadeTransitions(1000,login_form,1.0,0.0,a -> {
                forgotInfo_form.setVisible(true);
                forgotInfo_form.setOpacity(0.0);
                fadeTransitions(1000,forgotInfo_form,0.0,1.0,b -> {
                    login_form.setVisible(false);
                    login_form.setOpacity(1.0);
                });
            });
            clearSelectionToLogin();
        }else if(e.getSource() == gotTo_login){
            fadeTransitions(1000,forgotInfo_form,1.0,0.0,a -> {
                login_form.setVisible(true);
                login_form.setOpacity(0.0);
                fadeTransitions(1000,login_form,0.0,1.0,b -> {
                    forgotInfo_form.setVisible(false);
                    forgotInfo_form.setOpacity(1.0);
                });
            });
            clearSelectionToLogin();
        }else if(e.getSource() == gotToLoing_changePass){
            fadeTransitions(500,changepassword_form,1.0,0.0,a -> {

                login_form.setOpacity(0.0);
                login_form.setVisible(true);
                fadeTransitions(500,login_form,0.0,1.0,b -> clearSelectionToLogin());

                changepassword_form.setVisible(false);
                changepassword_form.setOpacity(1.0);
            });
        }
    }
    @FXML
    public void loginShowPass(ActionEvent e){
        if(login_checkbox.isSelected()){
            loing_password.setVisible(false);
            login_tpassword.setVisible(true);
        }else if(!login_checkbox.isSelected()){
            login_tpassword.setVisible(false);
            loing_password.setVisible(true);
        }
    }
    @FXML
    public void newAccountShowPass(ActionEvent e){
        if(showPassword_check.isSelected()){
            signin_password.setVisible(false);
            sigin_tpassword.setVisible(true);
        }else if(!showPassword_check.isSelected()){
            sigin_tpassword.setVisible(false);
            signin_password.setVisible(true);
        }
    }
    private final String[] list = {"مدیر","کاربر"};
    public void setAccountType(){
        ArrayList<String> l = new ArrayList<>(Arrays.asList(list));
        ObservableList<String> obList = FXCollections.observableArrayList(l);
        loginchoosaccount_box.setItems(obList);
        newAccount_typeBox.setItems(obList);
        accept_accountType.setItems(obList);
    }
    private final  String[] quetions = {"نام رنگ دلخواه تان چیست؟", "نام کتاب دلخواه تان چیست؟", "شماره مبایل تان چیست؟"};
    public void setQuestion(){
        ArrayList<String> q = new ArrayList<>(Arrays.asList(quetions));
        ObservableList<String> obsQuetions = FXCollections.observableArrayList(q);
        newAccount_question.setItems(obsQuetions);
        forhotchoose_question.setItems(obsQuetions);
    }
    @FXML
    public void propertyMethods(){
        login_tpassword.textProperty().bindBidirectional(loing_password.textProperty());
        sigin_tpassword.textProperty().bindBidirectional(signin_password.textProperty());

        accept_username.textProperty().bind(signIn_username.textProperty());
        accept_password.textProperty().bind(signin_password.textProperty());
        accept_answer.textProperty().bind(newAccount_answer.textProperty());

        newAccount_typeBox.getSelectionModel().selectedItemProperty().addListener(new ChangeListener<String>() {
            @Override
            public void changed(ObservableValue<? extends String> observable, String oldValue, String newValue) {
                accept_accountType.getSelectionModel().select(newValue);
            }
        });
    }
    @Override
    public void initialize(URL location, ResourceBundle resources) {
        setAccountType();
        setQuestion();
        propertyMethods();
        animateIcon(IconPane);
        animateIcon(IconPane1);

    }
}