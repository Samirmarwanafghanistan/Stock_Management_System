package com.example.stockmanagemntsystem;

import com.barcodelib.barcode.Linear;
import javafx.animation.ScaleTransition;
import javafx.application.Platform;
import javafx.beans.property.DoubleProperty;
import javafx.beans.property.SimpleDoubleProperty;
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
import javafx.scene.chart.*;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.AnchorPane;
import javafx.scene.paint.Color;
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
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.util.*;
import java.util.function.BinaryOperator;
import java.util.function.Predicate;
import java.util.function.ToIntFunction;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class DashBoardController implements Initializable {
    private Thread thread;
    private Connection con;
    private Statement st;
    private PreparedStatement pref;
    private ResultSet re;
    private String userImagePath;
    private String productImage;
    private String productBarCode;
    private int customerID;
    private double posX;
    private double posY;
    private String confirmationResponse;
    private Stage stage;

    private final Image information = new Image(Objects.requireNonNull(getClass().getResourceAsStream("information.png")),44,42,false,true);
    private final Image warning = new Image(Objects.requireNonNull(getClass().getResourceAsStream("warning.png")),44,42,false,true);
    private final Image error = new Image(Objects.requireNonNull(getClass().getResourceAsStream("error.png")),44,42,false,true);
    private final Image question = new Image(Objects.requireNonNull(getClass().getResourceAsStream("quetion.png")),44,42,false,true);
    private final Image sucess = new Image(Objects.requireNonNull(getClass().getResourceAsStream("Success1.png")),44,42,false,true);
    public void setStage(Stage stage){
        this.stage= stage;

        stage.setOnCloseRequest(e -> {
            if(!purchaseTable.getItems().isEmpty()){
                e.consume();
                loadAlert("پیام معلوماتی","لطفا تمام پرداخت ها را انجام دهید",information);
            }else{
                thread.interrupt();
            }
        });
    }
    @FXML
    private AnchorPane Inventory_form;
    @FXML
    private AnchorPane WorkerManage_form;
    @FXML
    private ComboBox<String> acceptAccount_box;
    @FXML
    private AnchorPane accountManage_form;
    @FXML
    private ComboBox<String> accountStatus_box;
    @FXML
    private ComboBox<String> accountType_box;
    @FXML
    private Button account_btn;
    @FXML
    private TableColumn<LoadProductData, String> accountstatus_col;
    @FXML
    private TableColumn<LoadProductData, String> account_type;
    @FXML
    private TableColumn<LoadProductData, String> accoutDate_create;
    @FXML
    private TableColumn<LoadProductData, String> accout_username;
    @FXML
    private TableColumn<LoadProductData, String> accoutn_password;
    @FXML
    private Button addProduct_btn;
    @FXML
    private AnchorPane addProduct_form;
    @FXML
    private Button add_user;
    @FXML
    private TextField answerQ_textfield;
    @FXML
    private TableColumn<LoadProductData, String> approve_account;
    @FXML
    private Button changeaccount_toxlsx;
    @FXML
    private Label clock_label;
    @FXML
    private DatePicker createDate_picker;
    @FXML
    private Button dashboard_btn;
    @FXML
    private AnchorPane dashboard_form;
    @FXML
    private Button delete_user;
    @FXML
    private Button employee_btn;
    @FXML
    private Button finance_btn;
    @FXML
    private AnchorPane finance_form;
    @FXML
    private ComboBox<String> forgotPass_comboBox;
    @FXML
    private Button getUser_image;
    @FXML
    private Button logout_btn;
    @FXML
    private AnchorPane main_form;
    @FXML
    private Button mangeInventory_btn;
    @FXML
    private Button notification_btn;
    @FXML
    private AnchorPane notification_form;
    @FXML
    private Label pageName_label;
    @FXML
    private TextField password_textfiled;
    @FXML
    private Button purchaseProduct_btn;
    @FXML
    private Button report_btn;
    @FXML
    private AnchorPane report_form;
    @FXML
    private Button reset_user;
    @FXML
    private AnchorPane sealing_form;
    @FXML
    private TextField search_textfield;
    @FXML
    private Button setting_btn;
    @FXML
    private AnchorPane softwareSetting_form;
    @FXML
    private Button update_user;
    @FXML
    private TableView<LoadUserAccounts> userAccout_table;
    @FXML
    private TableColumn<LoadProductData, String> PRODInvice_col;
    @FXML
    private ImageView useraccount_img;
    @FXML
    private TextField username_textfield;
    @FXML
    private Button addData_toExcel;
    @FXML
    private Button addDate_fromExcel;
    @FXML
    private Button add_product;
    @FXML
    private ImageView barcodeImage;
    @FXML
    private TextField buy_price;
    @FXML
    private TableColumn<LoadUserAccounts, String> countProdu_inbox;
    @FXML
    private Button delete_product;
    @FXML
    private Button generateBarCode;
    @FXML
    private Button getProductImage;
    @FXML
    private TextField prodcut_count;
    @FXML
    private TableColumn<LoadUserAccounts, String> productBuy_col;
    @FXML
    private DatePicker productCreate_date;
    @FXML
    private DatePicker productEntry_date;
    @FXML
    private DatePicker productExpire_date;
    @FXML
    private ComboBox<String> product_state;
    @FXML
    private TableColumn<LoadUserAccounts, String> productName_col;
    @FXML
    private TableColumn<LoadUserAccounts, String> productPurchase_col;
    @FXML
    private TableColumn<LoadUserAccounts, String> productType_col;
    @FXML
    private TableColumn<LoadUserAccounts, String> productCount_col;
    @FXML
    private TableColumn<LoadUserAccounts, String> productentry_col;
    @FXML
    private ImageView product_image;
    @FXML
    private TextField product_invoiceID;
    @FXML
    private TextField product_name;
    @FXML
    private TableColumn<LoadUserAccounts, String>productState_col;
    @FXML
    private TableView<LoadProductData> product_table;
    @FXML
    private ComboBox<String> product_type;
    @FXML
    private TextField productcount_inbox;
    @FXML
    private TextField purchase_date;
    @FXML
    private Button reset_product;
    @FXML
    private Button update_product;
    @FXML
    private CheckBox dateCheckBox;
    @FXML
    private CheckBox trunOnBarCode;
    @FXML
    private TextField invoiceID_purchase;
    @FXML
    private ComboBox<String> productType_purchase;
    @FXML
    private ComboBox<String> productName_purchase;
    @FXML
    private TextField purchasePrice_purchase;
    @FXML
    private Spinner<Integer> count;
    @FXML
    private DatePicker purchase_Date;
    @FXML
    private TableView<PurchaseTable> purchaseTable;
    @FXML
    private Button addPurchase_toTable;
    @FXML
    private Button print_bell;
    @FXML
    private Label amountPurchase;
    @FXML
    private Label modulsofpurchase;
    @FXML
    private TextField yourAmount;
    @FXML
    private TableColumn<PurchaseTable,String> PRName_purchase;
    @FXML
    private TableColumn<PurchaseTable,String> PType_purchase;
    @FXML
    private TableColumn<PurchaseTable,String> Ppurchase_price;
    @FXML
    private TableColumn<PurchaseTable,String> count_col;
    @FXML
    private TableColumn<PurchaseTable,String> purchaseDate_col;
    @FXML
    private TableColumn<PurchaseTable,String> amountOfPuchase;
    @FXML
    private Button searchPurchase;
    @FXML
    private Button resetPurhase_btn;
    @FXML
    private Button updatePurchaseBtn;
    @FXML
    private Button deletPurchaseBtn;
    @FXML
    private TextField productName_tpur;
    @FXML
    private TextField productType_textField;
    @FXML
    private Button returnProduct;
    @FXML
    private Button deleteProductGenralForm;
    @FXML
    private TextField searchGenralProduct;
    @FXML
    private TextField searchgernalPurchase;
    @FXML
    private TableColumn<PurchaseTable,String> cutomerID_Gcol;
    @FXML
    private TableColumn<PurchaseTable,String> prodID_gcol;
    @FXML
    private TableColumn<PurchaseTable,String> prodName_Gcol;
    @FXML
    private TableColumn<PurchaseTable,String> prodType_Gcol;
    @FXML
    private TableColumn<PurchaseTable,String> purchaePrice_Gcol;
    @FXML
    private TableColumn<PurchaseTable,String> count_Gcol;
    @FXML
    private TableColumn<PurchaseTable,String> purchaseDate_Gcol;
    @FXML
    private TableColumn<PurchaseTable,String> total_Gcol;

    @FXML
    private TableColumn<LoadProductData,String> prodiID_gcol;
    @FXML
    private TableColumn<LoadProductData,String> prodNameTable_Gcol;
    @FXML
    private TableColumn<LoadProductData,String> prodType_TablegenrallCol;
    @FXML
    private TableColumn<LoadProductData,String> prodbuyPirce_gernalTable;
    @FXML
    private TableColumn<LoadProductData,String> purchasePrice_generalTabCol;
    @FXML
    private TableColumn<LoadProductData,String> countGenrlaTabCol;
    @FXML
    private TableColumn<LoadProductData,String> insideCount_geralCol;
    @FXML
    private TableColumn<LoadProductData,String> enterPOS_gernalCol;
    @FXML
    private TableColumn<LoadProductData,String> prodState_geralTabCol;
    @FXML
    private TableView<PurchaseTable> purchaseTable_genral;
    @FXML
    private TableView<LoadProductData> allProduct_GenralTable;
    @FXML
    private BarChart<String,Integer> customerCountChart;
    @FXML
    private AreaChart<String, Integer> dailySellChart;
    @FXML
    private Label totalStrock;
    @FXML
    private Label totalInvest;
    @FXML
    private Label dailySell;
    @FXML
    private Label dailySellMoney;
    @FXML
    private Label cutomerCount;
    @FXML
    private Label clearnIncome;
    @FXML
    private TextField empName;
    @FXML
    private TextField empID;
    @FXML
    private TextField empFatherName;
    @FXML
    private ComboBox<String> empyAccountType;
    @FXML
    private TextArea empAddress;
    @FXML
    private DatePicker empEnterAdress;
    @FXML
    private TextField empPhoneNumber;
    @FXML
    private TextField empSalary;
    @FXML
    private ImageView empBarCode;
    @FXML
    private Button empBarCodeGenrate;
    @FXML
    private ImageView empImage;
    @FXML
    private Button getImage;
    @FXML
    private Button addEmp;
    @FXML
    private Button updateeMp;
    @FXML
    private Button deleteEmp;
    @FXML
    private Button resetEmp;
    @FXML
    private Button empToExacel;
    @FXML
    private TextField empSearch;
    @FXML
    private TableView<LoadEmployeeData> empTable;
    @FXML
    private TableColumn<LoadEmployeeData,String> empName_col;
    @FXML
    private TableColumn<LoadEmployeeData,String> empID_col;
    @FXML
    private TableColumn<LoadEmployeeData,String> empFName_col;
    @FXML
    private TableColumn<LoadEmployeeData,String> empType_col;
    @FXML
    private TableColumn<LoadEmployeeData,String> empPhoneNumber_col;
    @FXML
    private TableColumn<LoadEmployeeData,String> empAdress_col;
    @FXML
    private TableColumn<LoadEmployeeData,String> empEnteryDate_col;
    @FXML
    private TableColumn<LoadEmployeeData,String> empSalary_col;
    @FXML
    private BarChart<String,Integer> productCountChart;
    @FXML
    private Button largeProduct;
    @FXML
    private Button mediumProduct;
    @FXML
    private Button lowProduct;
    @FXML
    private Label generalTotalProduct;
    @FXML
    private Label GproductSum;
    @FXML
    private Label GtotalProdMoeny;
    @FXML
    private Label moreProdPurchase;
    @FXML
    private Label nearToendProd;
    @FXML
    private Label completeFinshProd;
    @FXML
    private Label outDateProduct;
    @FXML
    private Label notSellProd;
    @FXML
    private Label lastProdAdd;
    @FXML
    private Label lastProdAddTime;
    @FXML
    private Label lastSellProdTime;
    @FXML
    private Label lastSell;
    @FXML
    private PieChart pieChartProductState;
    @FXML
    private AreaChart<String,Integer> productInputOutput;
    @FXML
    private Label employeGerneral;
    @FXML
    private TextField consumeName;
    @FXML
    private TextField consumCount;
    @FXML
    private Button updateConsume;
    @FXML
    private Button addConsume;
    @FXML
    private Button restnConsume;
    @FXML
    private Button deleteConsume;
    @FXML
    private TableView<ConsumTable> consumeTable;
    @FXML
    private TableColumn<ConsumTable,String> consumName_col;
    @FXML
    private TableColumn<ConsumTable,String> consumeCount_col;
    @FXML
    private TableView<?> dailyIncomeTable;
    @FXML
    private TableColumn<?,?> dateIncome;
    @FXML
    private TableColumn<?,?> dailyIncome;
    @FXML
    private LineChart<?,?> dailyIncomechart;
    @FXML
    private Label otherConsumLabel;
    @FXML
    private Label customerSalaru;
    @FXML
    private Label todayIncomeCard;
    @FXML
    private CheckBox reportName_Check;
    @FXML
    private ComboBox<String> REproductType;
    @FXML
    private ComboBox<String> ReProdName;
    @FXML
    private  DatePicker ReStartDate;
    @FXML
    private DatePicker ReEndDate;
    @FXML
    private Button GenerateReport;
    @FXML
    private AreaChart<String,Integer> ReportChart;
    @FXML
    private Button reposrtgetData;
    @FXML
    private Button reportChangeToCSV;
    @FXML
    private TableView<PurchaseTable> ReportTable;
    @FXML
    private TableColumn<PurchaseTable,String> recus_id;
    @FXML
    private TableColumn<PurchaseTable,String> reProd_name;
    @FXML
    private TableColumn<PurchaseTable,String> reProd_id;
    @FXML
    private TableColumn<PurchaseTable,String> repProd_type;
    @FXML
    private TableColumn<PurchaseTable,String> reProd_price;
    @FXML
    private TableColumn<PurchaseTable,String> repProd_count;
    @FXML
    private TableColumn<PurchaseTable,String> repPtod_date;
    @FXML
    private TableColumn<PurchaseTable,String> repProd_total;
    @FXML
    private Button productInCheck;
    @FXML
    private Button productOutCheck;



    @FXML
    public void switchForms(ActionEvent e){
        if(e.getSource() == dashboard_btn){
            methodForHide(dashboard_form);
            setDashBoardChartData();
            setDailySellChartData();
            setDashBoardCardData1();
            setDashBoardCardData2();
            pageName_label.setText("صفحه : مدریتی گدام");
        }else if(e.getSource() == addProduct_btn){
            methodForHide(addProduct_form);
            pageName_label.setText("صفحه : اظافه کردن محصولات");
            setProdutData();
            createProductID();
            loadProductDateTable();
        } else if (e.getSource() == purchaseProduct_btn) {
            methodForHide(sealing_form);
            addUserAmount();
            setProdutData();
            purchase_Date.setValue(LocalDate.now());
            pageName_label.setText("صفحه : فروش محصولات");
        }else if(e.getSource() == mangeInventory_btn){
            methodForHide(Inventory_form);
            setTotalProductGeneraltable();
            setWeekPurchaseTableData();
            generalFormCardData();
            generalFormPiechartData();
            //productIOChartData();
            pageName_label.setText("صفحه : مدریت کل گدام");
        }else if(e.getSource() == report_btn){
            methodForHide(report_form);
            setProdutData();
            pageName_label.setText("صفحه : تولید راپور");
        }else if(e.getSource() == notification_btn){
            methodForHide(notification_form);
            pageName_label.setText("صفحه : اطلاع در باره محصولات");
        }else if(e.getSource() == finance_btn){
            methodForHide(finance_form);
            loadConsumerDataToTable();
            setConsumeFormCardData();
            pageName_label.setText("صفحه : مدریت مالی گدام");
        }else if(e.getSource() == employee_btn){
            methodForHide(WorkerManage_form);
            generateEmployID();
            setEmployeeData();
            loadEmployeeIDTable();
            pageName_label.setText("صفحه : مدریت کارمندان");
        }else if(e.getSource() == setting_btn){
            methodForHide(softwareSetting_form);
            pageName_label.setText("صفحه : تنظیمات نرم افزار");
        }else if(e.getSource() == account_btn){
            methodForHide(accountManage_form);
            pageName_label.setText("صفحه : مدریت حساب ها نرم افزار");
            setUserAccountBoxData();
            addUserDateToTable();
        }
    }
    @FXML
    public void methodForHide(AnchorPane pane){
        for(Node node : main_form.getChildren()){
            node.setVisible(false);
        }
        pane.setVisible(true);
    }
    @FXML
    public void setToolTip(Button btn, String text){
        Tooltip tip = new Tooltip(text);
        tip.setStyle("    -fx-background-color:  linear-gradient(to right bottom, #4e0ccc, #940ccc);\n" +
                "    -fx-background-radius: 4px;\n" +
                "    -fx-border-color: #fff;\n" +
                "    -fx-border-radius: 4px;\n" +
                "    -fx-border-width: 1.5px;\n" +
                "    -fx-text-fill: #fff;\n" +
                "    -fx-font-size: 14px;");
        btn.setTooltip(tip);
    }
    @FXML
    public void toolTips(){
        setToolTip(dashboard_btn,"بخش صفحه مدریتی");
        setToolTip(addProduct_btn,"بخش اظافه کردن محصولات");
        setToolTip(purchaseProduct_btn, "بخش فروش محصولات");
        setToolTip(mangeInventory_btn,"بخش مدریت کل گدام");
        setToolTip(report_btn, "بخش تولید کردن راپور");
        setToolTip(notification_btn, "بخش اطلاع درباره محصولات");
        setToolTip(finance_btn,"بخش مالی گدام");
        setToolTip(employee_btn, "بخش مدیریت کارمندان");
        setToolTip(setting_btn, "بخش تنظیمات نرم افزار");
        setToolTip(account_btn, "بخش مدیریت حساب ها نرم افزار");
        setToolTip(logout_btn,"خارج شدن از نرم افزار");
    }
    @FXML
    public void createClock(){
        Calendar calendar = new GregorianCalendar();
        String[] days = {"یکشنبه","دوشنبه","سه شنبه","چهارشنبه","پنجشنبه","جمعه","شنبه"};
        thread = new Thread() {
            @Override
            public void run(){
                SimpleDateFormat format = new SimpleDateFormat("yyyy/MM/dd 'at' hh:mm:ss a");
                while (!Thread.currentThread().isInterrupted()){
                    try{
                        Thread.sleep(1000);
                    }catch (InterruptedException e){
                        break;
                    }
                    Platform.runLater(() -> {
                        clock_label.setText(format.format(new Date()) + "  " + days[calendar.get(Calendar.DAY_OF_WEEK)-1]);
                    });
                }
            }
        };
        thread.setDaemon(true);
        thread.start();
    }
    @FXML
    public void logout(){
        if(!purchaseTable.getItems().isEmpty()){
            loadAlert("پیام معلوماتی","لطفا تمام پرداخت ها را انجام دهید",information);
        }else{
            loadConfirmationAlert("ایا میخواهید از سافتویر خارج شوید؟");
            if(confirmationResponse.equals("okay")){
                stage.close();
                thread.interrupt();
                try{
                    Stage stage1 = new Stage(StageStyle.TRANSPARENT);
                    FXMLLoader load = new FXMLLoader(getClass().getResource("hello-view.fxml"));
                    Parent root1 = load.load();

                    LoginPageController con = load.getController();
                    con.setStage(stage1);

                    Scene scene = new Scene(root1);

                    root1.setOnMousePressed(a -> {
                        posX = a.getSceneX();
                        posY = a.getSceneY();
                    });
                    root1.setOnMouseDragged(a -> {
                        stage1.setX(a.getScreenX() - posX);
                        stage1.setY(a.getScreenY() - posY);
                    });

                    Image img = new Image(Objects.requireNonNull(getClass().getResourceAsStream("icon.png")));
                    stage1.getIcons().add(img);

                    //new animatefx.animation.FadeIn(root1).play();
                    scene.setFill(Color.TRANSPARENT);
                    stage1.setScene(scene);
                    stage1.show();
                    scaleTransition(root1,700,0.0,0.0,1.0,1.0, null);

                }catch(IOException a){
                    a.printStackTrace();
                }
            }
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
    public void loadConfirmationAlert(String text){
        try {
            Stage st = new Stage(StageStyle.TRANSPARENT);
            st.initModality(Modality.APPLICATION_MODAL);
            FXMLLoader loader = new FXMLLoader(getClass().getResource("ConfirmationFXML.fxml"));
            Parent root = loader.load();

            ConfirmationAlerts data = loader.getController();
            data.setStage(st);
            data.setMessage(text);
            data.setParent(root);

            Scene s = new Scene(root);
            s.setFill(Color.TRANSPARENT);
            st.setScene(s);
            scaleTransition(root, 500, 0.0, 0.0, 1.0, 1.0, null);
            st.showAndWait();

            confirmationResponse = data.getBtnMessage();

        }catch (IOException e){
            e.printStackTrace();
        }
    }
    @FXML
    public ObservableList<LoadUserAccounts> loadUserData(){
      ObservableList<LoadUserAccounts> list = FXCollections.observableArrayList();
      con = DatabaseFiles.connectRDBM();
      String sql = "SELECT * FROM Users";
      try{
          assert con != null;
          st = con.createStatement();
          re = st.executeQuery(sql);

          LoadUserAccounts data;
          while(re.next()){
              data = new LoadUserAccounts(re.getString("UserName"),
                      re.getString("UserPassword"),
                      re.getString("AccountType"),
                      re.getString("Question"),
                      re.getString("Answer"),
                      re.getString("Approved"),
                      re.getString("Status"),
                      re.getString("DateCreated"),
                      re.getString("Image")
                      );
              list.add(data);
          }
      }catch (Exception e){
          e.printStackTrace();
      }finally {
          try{
              st.close();
              re.close();
              con.close();
          }catch (Exception e){

          }
      }
      return list;
    }
    private ObservableList<LoadUserAccounts> wholeData;
    @FXML
    public void addUserDateToTable(){
        wholeData = loadUserData();

        accout_username.setCellValueFactory(new PropertyValueFactory<>("username"));
        accoutn_password.setCellValueFactory(new PropertyValueFactory<>("userPassword"));
        account_type.setCellValueFactory(new PropertyValueFactory<>("accoutType"));
        approve_account.setCellValueFactory(new PropertyValueFactory<>("approved"));
        accountstatus_col.setCellValueFactory(new PropertyValueFactory<>("status"));
        accoutDate_create.setCellValueFactory(new PropertyValueFactory<>("dateCreated"));

        userAccout_table.setItems(wholeData);
    }
    @FXML
    public void selectAccountData(){
        LoadUserAccounts data = userAccout_table.getSelectionModel().getSelectedItem();
        int rowIndex = userAccout_table.getSelectionModel().getSelectedIndex();
        if((rowIndex-1) < -1){
            return;
        }

        username_textfield.setText(data.getUsername());
        password_textfiled.setText(data.getUserPassword());
        createDate_picker.setValue(LocalDate.parse(data.getDateCreated()));
        accountType_box.getSelectionModel().select(data.getAccoutType());
        acceptAccount_box.getSelectionModel().select(data.getApproved());
        accountStatus_box.getSelectionModel().select(data.getStatus());
        forgotPass_comboBox.getSelectionModel().select(data.getQuetion());
        answerQ_textfield.setText(data.getAnswer());

        userImagePath = data.getImageUrl();
        File f = new File(userImagePath);
        if(f.exists()){
            Image img = new Image(f.toString(),132,145,false,true);
            useraccount_img.setImage(img);
        }

    }
    @FXML
    public void setUserAccountBoxData(){
        String[] accountType = {"مدیر","کاربر"};
        String[] accontStatus = {"فعال","غیر فعال"};
        String[] accoutApproved = {"بلی","نخیر"};
        String[] forgotPassQuestions = {"نام رنگ دلخواه تان چیست؟", "نام کتاب دلخواه تان چیست؟", "شماره مبایل تان چیست؟"};
        ObservableList<String> list1 = FXCollections.observableArrayList(Arrays.asList(accountType));
        ObservableList<String> list2 = FXCollections.observableArrayList(Arrays.asList(accontStatus));
        ObservableList<String> list3 = FXCollections.observableArrayList(Arrays.asList(accoutApproved));
        ObservableList<String> list4 = FXCollections.observableArrayList(Arrays.asList(forgotPassQuestions));

        accountType_box.setItems(list1);
        acceptAccount_box.setItems(list3);
        accountStatus_box.setItems(list2);
        forgotPass_comboBox.setItems(list4);
    }
    @FXML
    public void addUserAccount(){
        con = DatabaseFiles.connectRDBM();
        String addData = "INSERT INTO Users (UserName, UserPassword, AccountType, Question, Answer, Approved, Status, DateCreated,Image) VALUES(?,?,?,?,?,?,?,?,?)";
        String checkData = "SELECT * FROM Users WHERE UserName = ?";
        try{
            pref = con.prepareStatement(addData);
            PreparedStatement pref1 = con.prepareStatement(checkData);
            if (username_textfield.getText().isEmpty() || password_textfiled.getText().isEmpty()
                    || createDate_picker.getValue() == null || accountType_box.getSelectionModel().isEmpty()
                    || acceptAccount_box.getSelectionModel().isEmpty() || accountStatus_box.getSelectionModel().isEmpty()
                    || forgotPass_comboBox.getSelectionModel().isEmpty() || answerQ_textfield.getText().isEmpty()
                    || userImagePath == null) {
                  loadAlert("پیام خطا","لطفا تمام معلومات  را وارد کنید!",error);
            }else{
                pref1.setString(1,username_textfield.getText());
                re = pref1.executeQuery();
                if(re.next()){
                    loadAlert("پیام خطا","نام کاربری کی شما وارد کردید قبلاُ موجود می باشند!",error);
                }else{
                    pref.setString(1,username_textfield.getText());
                    pref.setString(2,password_textfiled.getText());
                    pref.setString(3,accountType_box.getSelectionModel().getSelectedItem());
                    pref.setString(4, forgotPass_comboBox.getSelectionModel().getSelectedItem());
                    pref.setString(5, answerQ_textfield.getText());
                    pref.setString(6, acceptAccount_box.getSelectionModel().getSelectedItem());
                    pref.setString(7, accountStatus_box.getSelectionModel().getSelectedItem());
                    pref.setString(8,String.valueOf(createDate_picker.getValue()));
                    userImagePath = userImagePath.replace("\\","\\\\");
                    pref.setString(9,userImagePath);
                    pref.executeUpdate();
                    pref.close();
                    loadAlert("پیام کامیابی","معلومات شما به کامیابی ذخیره گردید!",sucess);
                    addUserDateToTable();
                    clearUserAccountSelection();
                }
                pref1.close();
                re.close();
            }
        }catch (Exception e){
            e.printStackTrace();
        }finally {
           try{
               pref.close();
               con.close();
           }catch (Exception e){
               e.printStackTrace();
           }
        }
    }
    @FXML
    public void updateUserAccount(){
        con = DatabaseFiles.connectRDBM();
        String sql = "UPDATE Users set UserName = ?,UserPassword = ?, AccountType = ?, Question = ?,Answer = ?,Approved = ?,Status= ?,DateCreated =?,Image = ? WHERE UserName = ?";
        try{
           pref = con.prepareStatement(sql);
            if (username_textfield.getText().isEmpty() || password_textfiled.getText().isEmpty()
                    || createDate_picker.getValue() == null || accountType_box.getSelectionModel().isEmpty()
                    || acceptAccount_box.getSelectionModel().isEmpty() || accountStatus_box.getSelectionModel().isEmpty()
                    || forgotPass_comboBox.getSelectionModel().isEmpty() || answerQ_textfield.getText().isEmpty()
                    || userImagePath.equals("") || userImagePath == null) {
                loadAlert("پیام خطا","لطفا یک حساب را از جدول انتخاب نمایید!",error);
            }else {
                pref.setString(1,username_textfield.getText());
                pref.setString(2,password_textfiled.getText());
                pref.setString(3,accountType_box.getSelectionModel().getSelectedItem());
                pref.setString(4, forgotPass_comboBox.getSelectionModel().getSelectedItem());
                pref.setString(5, answerQ_textfield.getText());
                pref.setString(6, acceptAccount_box.getSelectionModel().getSelectedItem());
                pref.setString(7, accountStatus_box.getSelectionModel().getSelectedItem());
                pref.setString(8,String.valueOf(createDate_picker.getValue()));
                pref.setString(9,userImagePath);
                pref.setString(10,username_textfield.getText());
                pref.executeUpdate();
                pref.close();
                loadAlert("پیام کامیابی","معلومات شما به کامیابی ذخیره گردید!",sucess);
                addUserDateToTable();
                clearUserAccountSelection();
            }

        }catch (Exception e){
            e.printStackTrace();
        }finally {
            try{
                pref.close();
                con.close();
            }catch (Exception e){
                e.printStackTrace();
            }
        }
    }
    @FXML
    public void clearUserAccountSelection(){
        username_textfield.clear();
        password_textfiled.clear();
        createDate_picker.setValue(null);
        accountType_box.getSelectionModel().clearSelection();
        acceptAccount_box.getSelectionModel().clearSelection();
        accountStatus_box.getSelectionModel().clearSelection();
        forgotPass_comboBox.getSelectionModel().clearSelection();
        answerQ_textfield.clear();
        userImagePath = null;
        useraccount_img.setImage(null);
    }
    @FXML
    public void importUserImage(){
        FileChooser chooser = new FileChooser();
        chooser.getExtensionFilters().addAll(new FileChooser.ExtensionFilter("only image file", "*.jpg","*.png"));
        File f = chooser.showOpenDialog(stage);
        if(f != null){
            userImagePath = f.getAbsolutePath();
            Image img = new Image(f.toString(),132,145,false,true);
            useraccount_img.setImage(img);
        }


    }
    @FXML
    public void deleteFromUserAccount(){
        String sql = "DELETE FROM Users WHERE UserName = ?";
        con = DatabaseFiles.connectRDBM();
        try{
            pref = con.prepareStatement(sql);
            if (username_textfield.getText().isEmpty() || password_textfiled.getText().isEmpty()
                    || createDate_picker.getValue() == null || accountType_box.getSelectionModel().isEmpty()
                    || acceptAccount_box.getSelectionModel().isEmpty() || accountStatus_box.getSelectionModel().isEmpty()
                    || forgotPass_comboBox.getSelectionModel().isEmpty() || answerQ_textfield.getText().isEmpty()
                    || userImagePath.equals("") || userImagePath == null) {
                loadAlert("پیام خطا", "لطفا یک حساب را از جدول انتخاب نمایید!", error);
            }else{
                loadConfirmationAlert("ایا میخواهید این حساب را حذف نمایید؟");
                if(confirmationResponse.equals("okay")){
                    pref.setString(1, username_textfield.getText());
                    pref.executeUpdate();
                    loadAlert("پیام کامیابی","حساب شما به کامیابی حذف گردید!",sucess);
                    addUserDateToTable();
                    clearUserAccountSelection();
                }else if(confirmationResponse.equals("no")){
                    loadAlert("پیام معلوماتی","حذف کرن حساب لغوه گردید!",information);
                }
            }
        }catch (Exception e){
            e.printStackTrace();
        }finally {
            try{
                pref.close();
                con.close();
            }catch (Exception e){
                e.printStackTrace();
            }
        }
    }
    @FXML
    public void importProductImage(){
        FileChooser chooser = new FileChooser();
        chooser.getExtensionFilters().addAll(new FileChooser.ExtensionFilter("only Image file" , "*.png","*.jpg"));

        File f = chooser.showOpenDialog(stage);
        if(f!=null){
            productImage = f.getAbsolutePath();
            Image img = new Image(f.toString(), 137,155,false,true);
            product_image.setImage(img);
        }
    }
    @FXML
    public ObservableList<LoadProductData> getProductData(){
        ObservableList<LoadProductData> data = FXCollections.observableArrayList();
        con = DatabaseFiles.connectRDBM();
        String sql = "SELECT * FROM Products";
        try{
            pref = con.prepareStatement(sql);
            re = pref.executeQuery();

            LoadProductData data1;
            while(re.next()){
                data1 = new LoadProductData(re.getString("InvoiceID"),
                        re.getString("ProductName"),
                        re.getString("ProductType"),
                        re.getString("BuyPrice"),
                        re.getString("PurchasePrice"),
                        re.getString("ProductCreateDate"),
                        re.getString("ProductExpireDate"),
                        re.getString("ProductEntryDate"),
                        re.getString("ProductCount"),
                        re.getString("ProductSums"),
                        re.getString("ProductSate"),
                        re.getString("BarCodePath"),
                        re.getString("ImagePath"));

                data.add(data1);
            }

            return data;
        }catch (Exception e){
            e.printStackTrace();
        }finally {
            try {
                pref.close();
                re.close();
                con.close();
            }catch (Exception e){
                e.printStackTrace();
            }
        }
        return null;
    }
    private ObservableList<LoadProductData> productData;
    @FXML
    public void loadProductDateTable(){
        productData = getProductData();

        PRODInvice_col.setCellValueFactory(new PropertyValueFactory<>("invoiceID"));
        productName_col.setCellValueFactory(new PropertyValueFactory<>("productName"));
        productType_col.setCellValueFactory(new PropertyValueFactory<>("productType"));
        productBuy_col.setCellValueFactory(new PropertyValueFactory<>("buyPrice"));
        productPurchase_col.setCellValueFactory(new PropertyValueFactory<>("purchasePrice"));
        productCount_col.setCellValueFactory(new PropertyValueFactory<>("productCount"));
        countProdu_inbox.setCellValueFactory(new PropertyValueFactory<>("productSums"));
        productentry_col.setCellValueFactory(new PropertyValueFactory<>("productEntryDate"));
        productState_col.setCellValueFactory(new PropertyValueFactory<>("productState"));

        product_table.setItems(productData);
    }
    @FXML
    public void createProductID(){
        String sql = "SELECT MAX(ID) FROM Products";
        con = DatabaseFiles.connectRDBM();
        try{
            pref = con.prepareStatement(sql);
            re = pref.executeQuery();
            if(re.next()){
                product_invoiceID.setText("PROD-"+(re.getInt("MAX(ID)")+1));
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
    public void addProduct(){
        String addProd = "INSERT INTO Products (InvoiceID, ProductName, ProductType, BuyPrice, PurchasePrice, ProductCreateDate,ProductExpireDate, ProductEntryDate, ProductCount, ProductSums, TotalProductMoney, ProductSate, BarCodePath, ImagePath)\n" +
                "VALUES(?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
        String checkInvoiceID = "SELECT * FROM Products WHERE InvoiceID = ?";
        String checkProductName = "SELECT * FROM Products WHERE ProductName = ?";
        con = DatabaseFiles.connectRDBM();
        try{
            pref = con.prepareStatement(addProd);

            if(product_name.getText().isEmpty()
                        || product_type.getSelectionModel().isEmpty()
                        || buy_price.getText().isEmpty()
                        || purchase_date.getText().isEmpty()
                        || productEntry_date.getValue() == null
                        || prodcut_count.getText().isEmpty()
                        || productcount_inbox.getText().isEmpty()
                        || product_state.getSelectionModel().isEmpty()
                        || productImage == null
                        || productBarCode == null
                ){
                    loadAlert("پیام خطا","لطفاُ تمام معلومات را وارد کنید!",error);
            }else{
                    PreparedStatement pref1 = con.prepareStatement(checkInvoiceID);
                    pref1.setString(1,product_invoiceID.getText());
                    re = pref1.executeQuery();

                    PreparedStatement pref2 = con.prepareStatement(checkProductName);
                    pref2.setString(1,product_name.getText());
                    ResultSet re1 = pref2.executeQuery();

                    if(re.next() || re1.next()){
                        loadAlert("پیام خطا","محصول با این شماره ثبت/نام موجود میباشند!",error);
                    }else{
                        String str = buy_price.getText().trim()+purchase_date.getText().trim()+prodcut_count.getText().trim()+productcount_inbox.getText().trim();
                        boolean isTrue = false;
                        boolean isBefore = false;
                        if(dateCheckBox.isSelected()){
                            isBefore = (productCreate_date.getValue().isAfter(productExpire_date.getValue()));
                        }else {
                            isBefore = false;
                        }
                        for(int x = 0; x<str.length(); x++){
                            if(Character.isLetter(str.charAt(x))){
                                isTrue = true;
                            }
                        }
                        if(isTrue || isBefore){
                            loadAlert("پیام خطاَ","لطفاَ معلومات را درست وارد کنید!",error);
                        }else{
                            pref.setString(1, product_invoiceID.getText());
                            pref.setString(2, product_name.getText());
                            pref.setString(3, product_type.getSelectionModel().getSelectedItem());
                            pref.setString(4, buy_price.getText());
                            pref.setString(5, purchase_date.getText());
                            if(dateCheckBox.isSelected()){
                                pref.setString(6, String.valueOf(productCreate_date.getValue()));
                                pref.setString(7, String.valueOf(productExpire_date.getValue()));
                            }else{
                                pref.setString(6, "null");
                                pref.setString(7, "null");
                            }
                            pref.setString(8, String.valueOf(productEntry_date.getValue()));
                            pref.setString(9, prodcut_count.getText());
                            pref.setString(10, productcount_inbox.getText());
                            int total = Integer.parseInt(buy_price.getText())*Integer.parseInt(prodcut_count.getText());
                            pref.setString(11, String.valueOf(total));
                            pref.setString(12, product_state.getSelectionModel().getSelectedItem());
                            productBarCode = productBarCode.replace("\\","\\\\");
                            pref.setString(13, productBarCode);
                            productImage = productImage.replace("\\","\\\\");
                            pref.setString(14, productImage);
                            pref.executeUpdate();

                            loadAlert("پیام کامیابی","معلومات شما به کامیابی ذخیره گردید!",sucess);
                            clearAddProductForm();
                            loadProductDateTable();
                        }
                    }
                    pref1.close();
                    pref2.close();
                    re.close();
                    re1.close();
            }
        }catch (Exception e){
            e.printStackTrace();
        }finally {
            try{
                pref.close();
                con.close();
            }catch (Exception e){
                e.printStackTrace();
            }
        }
    }
    public void activeDateInProductAddForm(){
        if(dateCheckBox.isSelected()){
            productCreate_date.setDisable(false);
            productExpire_date.setDisable(false);
        }else{
            productCreate_date.setDisable(true);
            productExpire_date.setDisable(true);
        }
    }
    @FXML
    public void clearAddProductForm(){
        product_invoiceID.clear();
        product_name.clear();
        product_type.getSelectionModel().clearSelection();
        buy_price.clear();
        purchase_date.clear();
        productCreate_date.setValue(null);
        productExpire_date.setValue(null);
        productCreate_date.setDisable(true);
        productExpire_date.setDisable(true);
        dateCheckBox.setSelected(false);
        productEntry_date.setValue(null);
        prodcut_count.clear();
        productcount_inbox.clear();
        product_state.getSelectionModel().clearSelection();
        productImage = null;
        productBarCode = null;
        barcodeImage.setImage(null);
        product_image.setImage(null);
        createProductID();
    }
    @FXML
    public void setProdutData(){
        List<String> list = new ArrayList<String>(Arrays.asList("خوراکه","نوشیدنی","ادویه"));
        ObservableList<String> li = FXCollections.observableArrayList(list);
        product_type.setItems(li);
        productType_purchase.setItems(li);
        REproductType.setItems(li);

        List<String> list1 = new ArrayList<String>(Arrays.asList("موجود","ختم","تاریخ تیر"));
        ObservableList<String> li1 = FXCollections.observableArrayList(list1);
        product_state.setItems(li1);
    }
    @FXML
    public void generateBarCode(){
       try{
           Linear barcode = new Linear();
           barcode.setType(Linear.CODE128B);
           barcode.setData(product_invoiceID.getText());
           barcode.setI(11.0f);
           String path = "D:\\StockManagementSystem\\BarCode\\"+product_invoiceID.getText()+".png";
           barcode.renderBarcode(path);

           File f = new File(path);
           if(f!=null){
               productBarCode = path;
               Image img = new Image(f.toString(),276,76,false,true);
               barcodeImage.setImage(img);
           }

       }catch (Exception e){
           e.printStackTrace();
       }
    }
    @FXML
    public void selectProductData(){
        LoadProductData data = product_table.getSelectionModel().getSelectedItem();
        int index = product_table.getSelectionModel().getSelectedIndex();
        if((index - 1) < -1){
            return;
        }
        product_invoiceID.setText(data.getInvoiceID());
        product_name.setText(data.getProductName());
        product_type.getSelectionModel().select(data.getProductType());
        buy_price.setText(data.getBuyPrice());
        purchase_date.setText(data.getPurchasePrice());
        String checkDate = data.getProductCreateDate();
        if(!checkDate.equals("null")){
            dateCheckBox.setSelected(true);
            productCreate_date.setDisable(false);
            productExpire_date.setDisable(false);
            productCreate_date.setValue(LocalDate.parse((data.getProductCreateDate())));
            productExpire_date.setValue(LocalDate.parse((data.getProductExpiryDate())));
        }else{
            dateCheckBox.setSelected(false);
            productCreate_date.setDisable(true);
            productExpire_date.setDisable(true);
            productCreate_date.setValue(null);
            productExpire_date.setValue(null);
        }
        productEntry_date.setValue(LocalDate.parse(data.getProductEntryDate()));
        prodcut_count.setText(data.getProductCount());
        productcount_inbox.setText(data.getProductSums());
        product_state.getSelectionModel().select(data.getProductState());
        productImage = data.getProductImage();
        productBarCode = data.getBarCodePath();
        File f = new File(productBarCode);
        if(f.exists()){barcodeImage.setImage(new Image(productBarCode, 276, 76, false, true));}
        File image = new File(productImage);
        if(image.exists()) {product_image.setImage(new Image(productImage,137,155,false,true));}
    }
    @FXML
    public void deleteProductData(){
        String sql = "DELETE FROM Products WHERE InvoiceID = ?";
        con = DatabaseFiles.connectRDBM();
        try{
            pref = con.prepareStatement(sql);
            if(product_name.getText().isEmpty()
                    || product_type.getSelectionModel().isEmpty()
                    || buy_price.getText().isEmpty()
                    || purchase_date.getText().isEmpty()
                    || productEntry_date.getValue() == null
                    || prodcut_count.getText().isEmpty()
                    || productcount_inbox.getText().isEmpty()
                    || product_state.getSelectionModel().isEmpty()
                    || productImage == null
                    || productBarCode == null
            ){
                loadAlert("پیام خطا","لطفاُ یک محصول را از جدول انتخاب کنید!!",error);
            }else{
                loadConfirmationAlert("آیا میخواهید محصول را حذف کنید؟");
                if(confirmationResponse.equals("okay")){
                    pref.setString(1,product_invoiceID.getText());
                    pref.executeUpdate();
                    loadAlert("پیام کامیابی","محصول شما به کامیابی حذف گردید!",sucess);
                    clearAddProductForm();
                    loadProductDateTable();
                }else if(confirmationResponse.equals("no")){
                    loadAlert("پیام معلوماتی","حذف کردن محصول لغوه گردید!",information);
                }
            }

        }catch (Exception e){
            e.printStackTrace();
        }
    }
    @FXML
    public void updateProductData(){
        String sql = "UPDATE Products SET InvoiceID =?, ProductName =?, ProductType =?, BuyPrice =?, PurchasePrice =?, ProductCreateDate =?, ProductExpireDate =?, ProductEntryDate =?, ProductCount =?, ProductSums =?, TotalProductMoney = ?,ProductSate =?, BarCodePath =?, ImagePath =? WHERE InvoiceID = ?";
        String update = "SELECT COUNT(ProductName) FROM Products WHERE ProductName = ?";
        con = DatabaseFiles.connectRDBM();
        try{
            pref = con.prepareStatement(sql);
            if(product_name.getText().isEmpty()
                    || product_type.getSelectionModel().isEmpty()
                    || buy_price.getText().isEmpty()
                    || purchase_date.getText().isEmpty()
                    || productEntry_date.getValue() == null
                    || prodcut_count.getText().isEmpty()
                    || productcount_inbox.getText().isEmpty()
                    || product_state.getSelectionModel().isEmpty()
                    || productImage == null
                    || productBarCode == null
            ){
                loadAlert("پیام خطا","لطفاُ یک محصول را از جدول انتخاب کنید!",error);
            }else{
                String str = buy_price.getText().trim()+purchase_date.getText().trim()+prodcut_count.getText().trim()+productcount_inbox.getText().trim();
                boolean isTrue = false;
                boolean isBefore = false;
                if(dateCheckBox.isSelected()){
                    isBefore = (productCreate_date.getValue().isAfter(productExpire_date.getValue()));
                }else {
                    isBefore = false;
                }
                for(int x = 0; x<str.length(); x++){
                    if(Character.isLetter(str.charAt(x))){
                        isTrue = true;
                    }
                }
                if(isTrue || isBefore){
                    loadAlert("پیام خطاَ","لطفاَ معلومات را درست وارد کنید!",error);
                }else{
                    pref.setString(1, product_invoiceID.getText());
                    pref.setString(2, product_name.getText());
                    pref.setString(3, product_type.getSelectionModel().getSelectedItem());
                    pref.setString(4, buy_price.getText());
                    pref.setString(5, purchase_date.getText());
                    if(dateCheckBox.isSelected()){
                        pref.setString(6, String.valueOf(productCreate_date.getValue()));
                        pref.setString(7, String.valueOf(productExpire_date.getValue()));
                    }else{
                        pref.setString(6, "null");
                        pref.setString(7, "null");
                    }
                    pref.setString(8, String.valueOf(productEntry_date.getValue()));
                    pref.setString(9, prodcut_count.getText());
                    pref.setString(10, productcount_inbox.getText());
                    int total = Integer.parseInt(buy_price.getText())*Integer.parseInt(prodcut_count.getText());
                    pref.setString(11, String.valueOf(total));
                    pref.setString(12, product_state.getSelectionModel().getSelectedItem());
                    pref.setString(13, productBarCode);
                    pref.setString(14, productImage);
                    pref.setString(15, product_invoiceID.getText());
                    pref.executeUpdate();

                    loadAlert("پیام کامیابی","معلومات شما به کامیابی جدید گردید!",sucess);
                    clearAddProductForm();
                    loadProductDateTable();
                }
            }
        }catch (Exception e){
            e.printStackTrace();
        }finally {
            try{
                pref.close();
                con.close();
            }catch (Exception e){
                e.printStackTrace();
            }
        }
    }
    @FXML
    public void trunOnBarCode(){
        if(trunOnBarCode.isSelected()){
            invoiceID_purchase.setDisable(false);
            clearPurchaseForm();
            productName_tpur.setVisible(true);
            productName_purchase.setVisible(false);
            productType_textField.setVisible(true);
            productType_purchase.setVisible(false);
        }else{
            productName_tpur.setVisible(false);
            productType_textField.setVisible(false);
            productType_purchase.setVisible(true);
            clearPurchaseForm();
            productName_purchase.setVisible(true);
            invoiceID_purchase.setDisable(true);
        }
    }
    private String productInvoicIDReadBarCode;
    @FXML
    public void readBarCode(){
           if(trunOnBarCode.isSelected()){
               String sql = "SELECT * FROM Products WHERE InvoiceID = ?";
               con = DatabaseFiles.connectRDBM();
               try{
                   pref = con.prepareStatement(sql);
                   if(invoiceID_purchase.getText().isEmpty()){
                       loadAlert("پیام اضطراری","بار کد یا شماره ثبت محصول را وارد کنید!",error);
                   }else{
                       pref.setString(1, invoiceID_purchase.getText().trim());
                       re = pref.executeQuery();
                       if(re.next()){
                           productType_textField.setText(re.getString("ProductType"));
                           productInvoicIDReadBarCode = re.getString("InvoiceID");
                           productName_tpur.setText(re.getString("ProductName"));
                           purchasePrice_purchase.setText(re.getString("PurchasePrice"));
                           int value =Integer.parseInt( re.getString("ProductCount"));

                           if(value==0){
                               loadAlert("پیام معلوماتی","محصول ذیل کاملاَن تمام شده.",information);
                               setSpinnerValue(0);
                           }else{
                               setSpinnerValue(value);
                           }
                       }else{
                           loadAlert("پیام خطا","بار کد یا شماره ثبت محصول شناسایی نشد!",error);
                       }
                       re.close();
                   }
               }catch (Exception e){
                   e.printStackTrace();
               }finally {
                   try{
                       pref.close();
                       con.close();
                   }catch (Exception e){
                       e.printStackTrace();
                   }
               }
           }
    }
    @FXML
    public void getProductNames(){
       if(!trunOnBarCode.isSelected()){
           String sql = "SELECT * FROM Products WHERE ProductType = ?";
           con = DatabaseFiles.connectRDBM();
           try{
               pref = con.prepareStatement(sql);
               pref.setString(1,productType_purchase.getSelectionModel().getSelectedItem());
               re = pref.executeQuery();
               ObservableList<String> list = FXCollections.observableArrayList();
               while(re.next()) {
                   list.add(re.getString("ProductName"));
               }
               productName_purchase.setItems(list);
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
    }
    private String purchaseProductID;
    @FXML
    public void getProductDataAfterNames(){
        String sql = "SELECT * FROM Products WHERE ProductName = ? AND ProductType= ?";
        con = DatabaseFiles.connectRDBM();
        try{
            pref = con.prepareStatement(sql);
            pref.setString(1, productName_purchase.getSelectionModel().getSelectedItem());
            pref.setString(2, productType_purchase.getSelectionModel().getSelectedItem());
            re = pref.executeQuery();
            purchasePrice_purchase.setText(re.getString("PurchasePrice"));
            String stringValue =  re.getString("ProductCount");
            purchaseProductID = re.getString("InvoiceID");
            if(stringValue != null){
                if(stringValue.equals("0")){
                    loadAlert("پیام معلوماتی","محصول ذیل کاملاَن تمام شده.",information);
                    setSpinnerValue(0);
                }else{
                    int value = Integer.parseInt(stringValue);
                    setSpinnerValue(value);
                }
            }
            re.close();
        }catch (Exception e){
            e.printStackTrace();
        }finally{
            try{
                pref.close();
                con.close();
            }catch (Exception e){
                e.printStackTrace();
            }
        }
    }
    @FXML
    public void setSpinnerValue(int value){
       SpinnerValueFactory<Integer> spinnerValue = new SpinnerValueFactory.IntegerSpinnerValueFactory(0,value,0,1);
       count.setValueFactory(spinnerValue);
   }
    @FXML
    public void clearPurchaseForm(){
        invoiceID_purchase.clear();
        productType_purchase.getSelectionModel().clearSelection();
        productName_purchase.getSelectionModel().clearSelection();
        purchasePrice_purchase.clear();
        yourAmount.clear();
        productType_textField.clear();
        productName_tpur.clear();
        amountPurchase.setText(totalCount + " افغانی ");
        setSpinnerValue(0);
    }
    private String productState;
    private String productCountString;
    private int buyPricel;
    @FXML
    public void payMoneyBtn(){
        String sql = "UPDATE Products SET ProductCount = ?, TotalProductMoney = ? WHERE InvoiceID = ?";
        String getCounts = "SELECT * FROM Products WHERE InvoiceID = ?";
        String checkState = "UPDATE Products SET ProductSate = ? WHERE InvoiceID = ?";
        try{
            if(purchaseTable.getItems().isEmpty()){
                loadAlert("پیام معلوماتی","هیچ محصول تا حال اظافه نشده",error);
            }else{
                loadConfirmationAlert("آیا از پرداخت پول مطمَن هستید؟");
                if(confirmationResponse.equals("okay")){
                    ObservableList<PurchaseTable> data= purchaseTable.getItems();
                    for(PurchaseTable d : data) {
                        con = DatabaseFiles.connectRDBM();
                        pref = con.prepareStatement(getCounts);
                        pref.setString(1, d.getInvoiceID());
                        re = pref.executeQuery();
                        if (re.next()) {
                            productCountString = re.getString("ProductCount");
                            buyPricel = Integer.parseInt(re.getString("BuyPrice"));
                        }
                        pref.close();
                        con.close();
                        int produtCount = Integer.parseInt(productCountString)-Integer.parseInt(d.getCount());
                        if(produtCount == 0){
                            Connection con2 = DatabaseFiles.connectRDBM();
                            PreparedStatement pref2 = con2.prepareStatement(checkState);
                            productState = (produtCount ==0) ? "ختم" : "موجود";
                            pref2.setString(1,productState);
                            pref2.setString(2,d.getInvoiceID());
                            pref2.executeUpdate();
                            con2.close();
                            pref2.close();
                        }

                        Connection con1 = DatabaseFiles.connectRDBM();
                        PreparedStatement pref1 = con1.prepareStatement(sql);

                        pref1.setString(1, String.valueOf(produtCount));
                        int totalCountMoney = produtCount*buyPricel;
                        pref1.setString(2, String.valueOf(totalCountMoney));
                        pref1.setString(3, d.getInvoiceID());
                        pref1.executeUpdate();
                        con1.close();
                        pref1.close();
                    }
                    amountPurchase.setText("0.0 افغانی");
                    totalCount = 0;
                    customerID = customerID+1;
                    loadAlert("پیام کامیابی","پرداخت پول به کامیابی انجام گردید!",sucess);
                    clearPurchaseForm();
                    loadPurchaseTableData();
                }else{
                    loadAlert("پیام معلوماتی","پرداخت پول لغوه گردید!",information);
                }
            }
        }catch (Exception e){
            e.printStackTrace();
        }
    }

    public void generateCustomerID(){
        con = DatabaseFiles.connectRDBM();
        String sql = "select CustomerID from PurchaseProduct WHERE ID = (SELECT MAX(ID) FROM PurchaseProduct)";
        try{
            pref = con.prepareStatement(sql);
            re = pref.executeQuery();
            String fullID = re.getString("CustomerID");
            if(fullID != null){
                String[] id = fullID.split("-");
                customerID = Integer.parseInt(id[1])+1;
            }else{
                customerID = 1;
            }

        }catch (Exception e){
            e.printStackTrace();
        }finally {
            try{
                pref.close();
                con.close();
            }catch (Exception e){
                e.printStackTrace();
            }
        }
    }
    @FXML
    public ObservableList<PurchaseTable> getThePurchaseProductData(){
        String sql = "SELECT * FROM PurchaseProduct WHERE CustomerID = ?";
        con = DatabaseFiles.connectRDBM();
        ObservableList<PurchaseTable> list = FXCollections.observableArrayList();
        try{
            pref = con.prepareStatement(sql);
            System.out.println("CustomerIDinDATA="+customerID);
            pref.setString(1, ("Customer-"+customerID));
            re = pref.executeQuery();
            PurchaseTable data;
            while(re.next()){
                data = new PurchaseTable(re.getString("InvoiceID"),re.getString("ProductName"),re.getString("ProductType"),re.getString("PurchasePrice"),
                        re.getString("ProductPurchaseDate"), re.getString("ProductCount"), re.getString("Total"));
                list.add(data);
            }
        }catch (Exception e){
            e.printStackTrace();
        }finally {
            try{
                con.close();
            }catch (Exception e){
                e.printStackTrace();
            }
        }
        return list;
    }
    @FXML
    public void loadPurchaseTableData(){
        ObservableList<PurchaseTable> data = getThePurchaseProductData();

        PRName_purchase.setCellValueFactory(new PropertyValueFactory<>("name"));
        PType_purchase.setCellValueFactory(new PropertyValueFactory<>("type"));
        Ppurchase_price.setCellValueFactory(new PropertyValueFactory<>("price"));
        count_col.setCellValueFactory(new PropertyValueFactory<>("count"));
        purchaseDate_col.setCellValueFactory(new PropertyValueFactory<>("date"));
        amountOfPuchase.setCellValueFactory(new PropertyValueFactory<>("total"));

        purchaseTable.setItems(data);
    }
    @FXML
    public void addPrchaseTable(){
        con = DatabaseFiles.connectRDBM();
        String sql = "INSERT INTO PurchaseProduct(CustomerID,InvoiceID,ProductName,ProductType,PurchasePrice,ProductPurchaseDate,ProductCount,Total) VALUES(?,?,?,?,?,?,?,?)";
        String checkProduct = "SELECT * FROM PurchaseProduct WHERE InvoiceID = ? AND CustomerID = ?";
        try{
            pref = con.prepareStatement(sql);
            if(trunOnBarCode.isSelected()){
                if(invoiceID_purchase.getText().isEmpty()
                        || productName_tpur.getText().isEmpty()
                        || productType_textField.getText().isEmpty()
                        || count.getValue() == 0
                        || purchasePrice_purchase.getText().isEmpty()){
                    loadAlert("پیام خطا","لطفاُ معلومات را کامل وارد کنید!",error);
                }else{
                    PreparedStatement pref1 = con.prepareStatement(checkProduct);
                    pref1.setString(1,invoiceID_purchase.getText());
                    pref1.setString(2,"Customer-"+customerID);
                    re = pref1.executeQuery();
                    if(re.next()){
                        loadAlert("پیام معلوماتی","در یک فروش شما میتوانید یک محصول را اظافه کنید!",information);
                    }else{
                        String str = purchasePrice_purchase.getText().trim();
                        boolean isTrue = false;
                        for(int x = 0; x<str.length(); x++){
                            if(Character.isLetter(str.charAt(x))){
                                isTrue = true;
                            }
                        }
                        if(isTrue){
                            loadAlert("پیام خطاَ","لطفاَ معلومات را درست وارد کنید!",error);
                        }else{
                            int total = (count.getValue()*Integer.parseInt(purchasePrice_purchase.getText()));

                            totalSet(total);
                            pref.setString(1, ("Customer-"+customerID));
                            pref.setString(2,productInvoicIDReadBarCode);
                            pref.setString(3,productName_tpur.getText());
                            pref.setString(4,productType_textField.getText());
                            pref.setString(5,purchasePrice_purchase.getText());
                            pref.setString(6,String.valueOf(purchase_Date.getValue()));
                            pref.setString(7,String.valueOf(count.getValue()));
                            pref.setString(8,String.valueOf(total));
                            pref.executeUpdate();
                            clearPurchaseForm();
                            loadPurchaseTableData();
                        }
                    }

                    pref1.close();
                    re.close();
                }
            }else{
                if(productName_purchase.getSelectionModel().isEmpty() || productType_purchase.getSelectionModel().isEmpty()
                        || purchasePrice_purchase.getText().isEmpty() || count.getValue() == 0){
                    loadAlert("پیام خطا","لطفاُ معلومات را کامل وارد کنید!",error);
                }else{
                    PreparedStatement pref1 = con.prepareStatement(checkProduct);
                    pref1.setString(1,purchaseProductID);
                    pref1.setString(2,"Customer-"+customerID);
                    re = pref1.executeQuery();
                    if(re.next()){
                        loadAlert("پیام معلوماتی","در یک فروش شما میتوانید یک محصول را اظافه کنید!",information);
                    }else {
                        String str = purchasePrice_purchase.getText().trim();
                        boolean isTrue = false;
                        for(int x = 0; x<str.length(); x++){
                            if(Character.isLetter(str.charAt(x))){
                                isTrue = true;
                            }
                        }
                        if(isTrue){
                            loadAlert("پیام خطاَ","لطفاَ معلومات را درست وارد کنید!",error);
                        }else{
                            int total = (count.getValue()*Integer.parseInt(purchasePrice_purchase.getText()));
                            totalSet(total);
                            pref.setString(1, "Customer-"+customerID);
                            pref.setString(2,purchaseProductID);
                            pref.setString(3,productName_purchase.getSelectionModel().getSelectedItem());
                            pref.setString(4,productType_purchase.getSelectionModel().getSelectedItem());
                            pref.setString(5,purchasePrice_purchase.getText());
                            pref.setString(6,String.valueOf(purchase_Date.getValue()));
                            pref.setString(7,String.valueOf(count.getValue()));
                            pref.setString(8,String.valueOf(total));
                            pref.executeUpdate();

                        }
                        clearPurchaseForm();
                        loadPurchaseTableData();
                    }
                    pref1.close();
                    re.close();
                }
            }
        }catch (Exception e){
            e.printStackTrace();
        }finally {
            try {
                pref.close();
                con.close();
            }catch (Exception e){
                e.printStackTrace();
            }
        }
    }
    private double totalCount;
    @FXML
    public void totalSet(int total){
        totalCount += total;
        amountPurchase.setText(totalCount +" افغانی");
    }
    @FXML
    public void addUserAmount(){
        yourAmount.textProperty().addListener(new ChangeListener<String>() {
            @Override
            public void changed(ObservableValue<? extends String> observable, String oldValue, String newValue) {
                for(int x = 0; x<newValue.length(); x++){
                    if(!Character.isLetter(newValue.charAt(x))){
                        double total = totalCount;
                        double addUser = Double.parseDouble(newValue);
                        modulsofpurchase.setText((addUser-total) + " افغانی ");
                    }
                }
            }
        });
    }
    private String productID;
    private String getTotal;
   public void getID(String invoiceID){
       con = DatabaseFiles.connectRDBM();
       String sql = "SELECT ID FROM PurchaseProduct WHERE CustomerID =? AND InvoiceID = ?";
       try{
           pref = con.prepareStatement(sql);
           System.out.println("CustomerID" + customerID);
           pref.setString(1, "Customer-"+customerID);
           pref.setString(2, invoiceID);
           re = pref.executeQuery();
           productID = re.getString("ID");
       }catch (Exception e){
           e.printStackTrace();
       }finally {
           try {
               pref.close();
               re.close();
               con.close();
           }catch (Exception e){
               e.printStackTrace();
           }
       }
   }
    @FXML
    public void selectPurchaseTable(){
        PurchaseTable data = purchaseTable.getSelectionModel().getSelectedItem();
        getID(data.getInvoiceID());
        getTotal = data.getTotal();
        System.out.println("ID: "+productID);
        System.out.println(data.getCount());
        invoiceID_purchase.setText(data.getInvoiceID());

        if(trunOnBarCode.isSelected()){
            productName_tpur.setText(data.getName());
            productType_textField.setText(data.getType());
        }else{
            productType_purchase.getSelectionModel().select(data.getType());
            productName_purchase.getSelectionModel().select(data.getName());
        }
        readBarCode();
        purchasePrice_purchase.setText(data.getPrice());
        count.getValueFactory().setValue(Integer.parseInt(data.getCount()));
        purchase_Date.setValue(LocalDate.parse(data.getDate()));
        amountPurchase.setText(data.getTotal() + " افغانی ");
    }
    @FXML
    public void updatePurchase(){
        con = DatabaseFiles.connectRDBM();
        String sql = "UPDATE PurchaseProduct SET CustomerID =?, InvoiceID =?, ProductName = ?, ProductType =?, PurchasePrice =?, ProductPurchaseDate =?, ProductCount =?, Total =? WHERE ID = ?";
        try{
            pref = con.prepareStatement(sql);
            if(trunOnBarCode.isSelected()){
                if(invoiceID_purchase.getText().isEmpty()
                        || productName_tpur.getText().isEmpty()
                        || productType_textField.getText().isEmpty()
                        || count.getValue() == 0
                        || purchasePrice_purchase.getText().isEmpty()
                        || productID == null){
                    loadAlert("پیام خطا","لطفاُ معلومات را کامل وارد کنید!",error);
                }else{
                    String str = purchasePrice_purchase.getText().trim();
                    boolean isTrue = false;
                    for(int x = 0; x<str.length(); x++){
                        if(Character.isLetter(str.charAt(x))){
                            isTrue = true;
                        }
                    }
                    if(isTrue){
                        loadAlert("پیام خطاَ","لطفاَ معلومات را درست وارد کنید!",error);
                    }else{
                        pref.setString(1, "Customer-"+customerID);
                        pref.setString(2, invoiceID_purchase.getText());
                        pref.setString(3,productName_tpur.getText());
                        pref.setString(4, productType_textField.getText());
                        pref.setString(5,purchasePrice_purchase.getText());
                        pref.setString(6,String.valueOf(purchase_Date.getValue()));
                        pref.setString(7,String.valueOf(count.getValue()));
                        int total = count.getValue()*Integer.parseInt(purchasePrice_purchase.getText());
                        pref.setString(8, String.valueOf(total));
                        pref.setString(9,productID);
                        pref.executeUpdate();

                        totalCount = (totalCount - Double.parseDouble(getTotal)) + total;
                        amountPurchase.setText(totalCount + " افغانی ");

                        productID = null;

                        loadPurchaseTableData();
                        clearPurchaseForm();
                    }
                }
            }else{
                if(productName_purchase.getSelectionModel().isEmpty() || productType_purchase.getSelectionModel().isEmpty()
                        || purchasePrice_purchase.getText().isEmpty() || count.getValue() == 0 || productID == null){
                    loadAlert("پیام خطا","لطفاُ معلومات را کامل وارد کنید!",error);
                }else{
                    String str = purchasePrice_purchase.getText().trim();
                    boolean isTrue = false;
                    for(int x = 0; x<str.length(); x++){
                        if(Character.isLetter(str.charAt(x))){
                            isTrue = true;
                        }
                    }
                    if(isTrue){
                        loadAlert("پیام خطاَ","لطفاَ معلومات را درست وارد کنید!",error);
                    }else{
                        pref.setString(1, "Customer-"+customerID);
                        pref.setString(2, invoiceID_purchase.getText());
                        pref.setString(3,productName_purchase.getSelectionModel().getSelectedItem());
                        pref.setString(4, productType_purchase.getSelectionModel().getSelectedItem());
                        pref.setString(5,purchasePrice_purchase.getText());
                        pref.setString(6,String.valueOf(purchase_Date.getValue()));
                        pref.setString(7,String.valueOf(count.getValue()));
                        int total = count.getValue()*Integer.parseInt(purchasePrice_purchase.getText());
                        pref.setString(8, String.valueOf(total));
                        pref.setString(9,productID);
                        pref.executeUpdate();

                        productID = null;

                        totalCount = (totalCount - Double.parseDouble(getTotal)) + total;
                        amountPurchase.setText(totalCount + " افغانی ");

                        loadPurchaseTableData();
                        clearPurchaseForm();
                    }
                }
            }

        }catch (Exception e){
            e.printStackTrace();
        }finally {
            try{
                pref.close();
                re.close();
            }catch (Exception e){
                e.printStackTrace();
            }
        }
   }
   @FXML
   public void deletePurchaseProduct(){
       String sql = "DELETE FROM PurchaseProduct WHERE ID = ?";
       con = DatabaseFiles.connectRDBM();
       try {
           pref = con.prepareStatement(sql);
           if(invoiceID_purchase.getText().isEmpty() || productID == null){
               loadAlert("پیام خطا","لطفا یک محصول را از ثبتَ انتخاب کنید.",error);
           }else{
               pref.setString(1,productID);
               pref.executeUpdate();
               loadAlert("پیام کامیابی","محصول به کامیابی حذف گردید.",sucess);

               totalCount = (totalCount - Double.parseDouble(getTotal));
               amountPurchase.setText(totalCount + " افغانی ");

               productID = null;

               clearPurchaseForm();
               loadPurchaseTableData();
           }
       }catch (Exception e){
           e.printStackTrace();
       }finally {
           try{
               pref.close();
               con.close();
           }catch (Exception e){
               e.printStackTrace();
           }
       }
   }
   @FXML
   public void setTotalProductGeneraltable(){
       ObservableList<LoadProductData> data = getProductData();

       prodiID_gcol.setCellValueFactory(new PropertyValueFactory<>("invoiceID"));
       prodNameTable_Gcol.setCellValueFactory(new PropertyValueFactory<>("productName"));
       prodType_TablegenrallCol.setCellValueFactory(new PropertyValueFactory<>("productType"));
       prodbuyPirce_gernalTable.setCellValueFactory(new PropertyValueFactory<>("buyPrice"));
       purchasePrice_generalTabCol.setCellValueFactory(new PropertyValueFactory<>("purchasePrice"));
       countGenrlaTabCol.setCellValueFactory(new PropertyValueFactory<>("productCount"));
       insideCount_geralCol.setCellValueFactory(new PropertyValueFactory<>("productSums"));
       enterPOS_gernalCol.setCellValueFactory(new PropertyValueFactory<>("productEntryDate"));
       prodState_geralTabCol.setCellValueFactory(new PropertyValueFactory<>("productState"));

       allProduct_GenralTable.setItems(data);
   }

   private String employeeID;
   @FXML
   public void generateEmployID(){
       String sql = "SELECT MAX(ID) FROM Employee";
       con = DatabaseFiles.connectRDBM();
       try{
           pref = con.prepareStatement(sql);
           re = pref.executeQuery();
           if(re.next()){
               employeeID = "EMP-"+ (re.getInt("MAX(ID)")+1);
               empID.setText(employeeID);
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
  public void addEmployee(){
       String sql = "INSERT INTO Employee(EmployeeID, EmpName, EmpFatherName, EmpType, EmpPhoneNum, EmpAddress, EmpEnteryDate, EmpSalary, EmpBarCode, EmpImage) VALUES(?,?,?,?,?,?,?,?,?,?)";
       String checkStatus = "SELECT * FROM Employee WHERE EmployeeID = ?";
       con = DatabaseFiles.connectRDBM();
       try{
           if(empName.getText().isEmpty() || empFatherName.getText().isEmpty()
                   || empyAccountType.getSelectionModel().getSelectedItem().isEmpty() || empPhoneNumber.getText().isEmpty()
                   || empAddress.getText().isEmpty() || empEnterAdress.getValue() == null || empSalary.getText().isEmpty()
                   || empImagePaht == null || empBarCodePath == null){
               loadAlert("پیام خطا","لطفا معلومات را کامل وارد کنید!",error);
           }else{
               pref = con.prepareStatement(checkStatus);
               pref.setString(1, empID.getText());
               re = pref.executeQuery();
               if(re.next()){
                   loadAlert("پیام خطا","کارمند با این شماره ثبت موجود می باشند.",error);
               }else{
                   String str = empSalary.getText().trim();
                   boolean isTrue = false;
                   for(int x = 0; x<str.length(); x++){
                       if(Character.isLetter(str.charAt(x))){
                           isTrue = true;
                       }
                   }
                   if(isTrue){
                       loadAlert("پیام خطاَ","لطفاَ معلومات را درست وارد کنید!",error);
                   }else{
                       pref = con.prepareStatement(sql);
                       pref.setString(1,empID.getText());
                       pref.setString(2, empName.getText());
                       pref.setString(3, empFatherName.getText());
                       pref.setString(4,empyAccountType.getSelectionModel().getSelectedItem());
                       pref.setString(5,empPhoneNumber.getText());
                       pref.setString(6,empAddress.getText());
                       pref.setString(7, String.valueOf(empEnterAdress.getValue()));
                       pref.setString(8,empSalary.getText());
                       empBarCodePath = empBarCodePath.replace("\\", "\\\\");
                       pref.setString(9,empBarCodePath);
                       empImagePaht = empImagePaht.replace("\\","\\\\");
                       pref.setString(10, empImagePaht);
                       pref.executeUpdate();

                       loadAlert("پیام کامیابی","معلومات شما به کامیابی ذخیره گردید.",sucess);

                       pref.close();
                       clearEmployeeForm();
                       loadEmployeeIDTable();
                   }
               }
              re.close();
           }
       }catch (Exception e){
           e.printStackTrace();
       }finally {
           try {
               pref.close();
               con.close();
           }catch (Exception e){
               e.printStackTrace();
           }
       }
   }
  @FXML
  public void updateEmployee(){
       String sql = "UPDATE Employee SET EmployeeID = ?, EmpName = ?, EmpFatherName = ?, EmpType = ?, EmpPhoneNum = ?, EmpAddress = ?, EmpEnteryDate = ?, EmpSalary =?, EmpBarCode =?, EmpImage = ? WHERE EmployeeID = ?";
       con = DatabaseFiles.connectRDBM();
       try{
           pref = con.prepareStatement(sql);
           if(empName.getText().isEmpty() || empFatherName.getText().isEmpty()
                   || empyAccountType.getSelectionModel().getSelectedItem().isEmpty() || empPhoneNumber.getText().isEmpty()
                   || empAddress.getText().isEmpty() || empEnterAdress.getValue() == null || empSalary.getText().isEmpty()
                   || empImagePaht == null || empBarCodePath == null){
               loadAlert("پیام خطا","لطفا معلومات را کامل وارد کنید!",error);
           }else{
               String str = empSalary.getText().trim();
               boolean isTrue = false;
               for(int x = 0; x<str.length(); x++){
                   if(Character.isLetter(str.charAt(x))){
                       isTrue = true;
                   }
               }
               if(isTrue){
                   loadAlert("پیام خطاَ","لطفاَ معلومات را درست وارد کنید!",error);
               }else{
                   pref.setString(1,empID.getText());
                   pref.setString(2, empName.getText());
                   pref.setString(3, empFatherName.getText());
                   pref.setString(4,empyAccountType.getSelectionModel().getSelectedItem());
                   pref.setString(5,empPhoneNumber.getText());
                   pref.setString(6,empAddress.getText());
                   pref.setString(7, String.valueOf(empEnterAdress.getValue()));
                   pref.setString(8,empSalary.getText());
                   pref.setString(9,empBarCodePath);
                   pref.setString(10, empImagePaht);
                   pref.setString(11, empID.getText());
                   pref.executeUpdate();

                   clearEmployeeForm();
                   loadEmployeeIDTable();
               }
           }
       }catch (Exception e){
           e.printStackTrace();
       }finally {
           try {
               pref.close();
               con.close();
           }catch (Exception e){
               e.printStackTrace();
           }
       }
   }
   @FXML
   public void deleteEmployee(){
       String sql = "DELETE FROM Employee WHERE EmployeeID = ?";
       con = DatabaseFiles.connectRDBM();
       try{
           pref = con.prepareStatement(sql);
           if(empName.getText().isEmpty() || empFatherName.getText().isEmpty()
                   || empyAccountType.getSelectionModel().getSelectedItem().isEmpty() || empPhoneNumber.getText().isEmpty()
                   || empAddress.getText().isEmpty() || empEnterAdress.getValue() == null || empSalary.getText().isEmpty()
                   || empImagePaht == null || empBarCodePath == null){
               loadAlert("پیام خطا","لطفا معلومات را کامل وارد کنید!",error);
           }else{
              loadConfirmationAlert("ایا میخواهید کارمند ذیل را حذف کنید؟");
              if(confirmationResponse.equals("okay")){
                  pref.setString(1,empID.getText());
                  pref.executeUpdate();

                  loadEmployeeIDTable();
                  clearEmployeeForm();
              }
           }
       }catch (Exception e){
           e.printStackTrace();
       }
   }
   @FXML
   public void clearEmployeeForm(){
       empID.clear();
       empName.clear();
       empFatherName.clear();
       empyAccountType.getSelectionModel().clearSelection();
       empPhoneNumber.clear();
       empAddress.clear();
       empEnterAdress.setValue(null);
       empSalary.clear();
       empBarCodePath = null;
       empImagePaht = null;
       empBarCode.setImage(null);
       empImage.setImage(null);
       generateEmployID();
   }
   @FXML
   public void selectEmployee(){
       LoadEmployeeData data = empTable.getSelectionModel().getSelectedItem();

       empID.setText(data.getEmployeeID());
       empName.setText(data.getEmpName());
       empFatherName.setText(data.getEmpFatherName());
       empyAccountType.getSelectionModel().select(data.getEmpType());
       empPhoneNumber.setText(data.getEmpPhoneName());
       empAddress.setText(data.getEmpAddress());
       empEnterAdress.setValue(LocalDate.parse(data.getEmpEntryDate()));
       empSalary.setText(data.getEmpSalary());
       empBarCodePath = data.getEmpBarCode();
       empImagePaht = data.getEmpImage();
       if(empBarCodePath != null || empImagePaht != null){
           Image barCode = new Image(empBarCodePath,276,81,false,true);
           Image image = new Image(empImagePaht,137,155,false,true);
           empBarCode.setImage(barCode);
           empImage.setImage(image);
       }

   }
   private String empBarCodePath;
   @FXML
    public void generateEmployeeBarCode(){
        try{
            Linear barcode = new Linear();
            barcode.setType(Linear.CODE128B);
            barcode.setData(empID.getText());
            barcode.setI(11.0f);
            String path = "D:\\StockManagementSystem\\EmployeeBarCode\\"+empID.getText()+".png";
            barcode.renderBarcode(path);

            File f = new File(path);
            if(f != null){
                empBarCodePath = path;
                Image img = new Image(f.toString(),276,81,false,true);
                empBarCode.setImage(img);
            }
        }catch (Exception e){
            e.printStackTrace();
        }
    }
   private String empImagePaht;
   @FXML
   public void getEmployeeImage(){
       FileChooser fileChooser = new FileChooser();
       fileChooser.getExtensionFilters().addAll(new FileChooser.ExtensionFilter("onyl image files", "*jpg" , "*.png"));

       File f = fileChooser.showOpenDialog(stage);
       if(f != null){
           empImagePaht = f.getAbsolutePath();
           Image img = new Image(empImagePaht,137,155,false,true);
           empImage.setImage(img);
       }
   }
   @FXML
   public void setEmployeeData(){
       String[] empType = {"مدیر","فروشنده", "گدام دار","کاریگر"};
       ArrayList<String> list = new ArrayList<>(Arrays.asList(empType));
       ObservableList<String> list1 = FXCollections.observableArrayList(list);
       empyAccountType.setItems(list1);
   }
   @FXML
   public ObservableList<LoadEmployeeData> getEmployeeCompleteData(){
       ObservableList<LoadEmployeeData> data = FXCollections.observableArrayList();
       String sql = "SELECT * FROM Employee";
       con = DatabaseFiles.connectRDBM();
       try{
           pref = con.prepareStatement(sql);
           re = pref.executeQuery();
           LoadEmployeeData list;
           while(re.next()){
               list = new LoadEmployeeData(re.getString("EmployeeID"), re.getString("EmpName"), re.getString("EmpFatherName"), re.getString("EmpType")
                       , re.getString("EmpPhoneNum"), re.getString("EmpAddress"), re.getString("EmpEnteryDate"), re.getString("EmpSalary"), re.getString("EmpBarCode"), re.getString("EmpImage"));
               data.add(list);
           }
       }catch (Exception e){
           e.printStackTrace();
       }finally {
           try {
               pref.close();
               re.close();
               con.close();
           }catch (Exception e){
               e.printStackTrace();
           }
       }
       return data;
   }
   @FXML
   public void loadEmployeeIDTable(){
       ObservableList<LoadEmployeeData> data = getEmployeeCompleteData();

       empID_col.setCellValueFactory(new PropertyValueFactory<>("employeeID"));
       empName_col.setCellValueFactory(new PropertyValueFactory<>("empName"));
       empFName_col.setCellValueFactory(new PropertyValueFactory<>("empFatherName"));
       empType_col.setCellValueFactory(new PropertyValueFactory<>("empType"));
       empPhoneNumber_col.setCellValueFactory(new PropertyValueFactory<>("empPhoneName"));
       empAdress_col.setCellValueFactory(new PropertyValueFactory<>("empAddress"));
       empEnteryDate_col.setCellValueFactory(new PropertyValueFactory<>("empEntryDate"));
       empSalary_col.setCellValueFactory(new PropertyValueFactory<>("empSalary"));

       empTable.setItems(data);
   }
   @FXML
   public ObservableList<PurchaseTable> getWeeklyPurchaseData(){
       ObservableList<PurchaseTable> data = FXCollections.observableArrayList();
       String sql = "select * from PurchaseProduct where ProductPurchaseDate >= datetime('now', '-7 days') ORDER BY datetime(ProductPurchaseDate) ASC";
       con = DatabaseFiles.connectRDBM();
       try{
           pref = con.prepareStatement(sql);
           re = pref.executeQuery();
           PurchaseTable getData;
           while(re.next()){
               getData = new PurchaseTable(re.getString("ID"),re.getString("CustomerID"),re.getString("InvoiceID"),re.getString("ProductName"),re.getString("ProductType"),re.getString("PurchasePrice"),
                       re.getString("ProductPurchaseDate"), re.getString("ProductCount"), re.getString("Total"));
               data.add(getData);
           }
       }catch (Exception e){
           e.printStackTrace();
       }finally {
           try {
               pref.close();
               re.close();
               con.close();
           }catch (Exception e){
               e.printStackTrace();
           }
       }
       return data;
   }
   @FXML
   public void setWeekPurchaseTableData(){
       ObservableList<PurchaseTable> data = getWeeklyPurchaseData();

       cutomerID_Gcol.setCellValueFactory(new PropertyValueFactory<>("cutomerID"));
       prodID_gcol.setCellValueFactory(new PropertyValueFactory<>("InvoiceID"));
       prodName_Gcol.setCellValueFactory(new PropertyValueFactory<>("name"));
       prodType_Gcol.setCellValueFactory(new PropertyValueFactory<>("type"));
       purchaePrice_Gcol.setCellValueFactory(new PropertyValueFactory<>("price"));
       count_Gcol.setCellValueFactory(new PropertyValueFactory<>("count"));
       purchaseDate_Gcol.setCellValueFactory(new PropertyValueFactory<>("date"));
       total_Gcol.setCellValueFactory(new PropertyValueFactory<>("total"));

       purchaseTable_genral.setItems(data);
   }
   @FXML
   public void setDashBoardChartData(){
       customerCountChart.getData().clear();
       String dailyCustomer = "SELECT * FROM (SELECT ProductPurchaseDate, COUNT(DISTINCT CustomerID) AS countCustomer FROM PurchaseProduct GROUP BY ProductPurchaseDate ORDER BY datetime(ProductPurchaseDate) DESC LIMIT 6) ORDER BY datetime(ProductPurchaseDate) ASC";
       con = DatabaseFiles.connectRDBM();
       try{

            pref = con.prepareStatement(dailyCustomer);
            re = pref.executeQuery();
           XYChart.Series<String,Integer> dailyCustomerCharData = new XYChart.Series<>();
           dailyCustomerCharData.setName("مشتریان روزانه");
            while(re.next()){
                dailyCustomerCharData.getData().add(new XYChart.Data<>(re.getString("ProductPurchaseDate"),Integer.parseInt(re.getString("countCustomer"))));
            }
           customerCountChart.getData().add(dailyCustomerCharData);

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
   public void setDailySellChartData(){
       dailySellChart.getData().clear();
       String dailySell = "SELECT * FROM (SELECT ProductPurchaseDate, SUM(Total) AS sumTotal FROM PurchaseProduct GROUP BY ProductPurchaseDate ORDER BY datetime(ProductPurchaseDate) DESC LIMIT 9) ORDER BY datetime(ProductPurchaseDate) ASC";
       con = DatabaseFiles.connectRDBM();
       try{
           pref = con.prepareStatement(dailySell);
           re = pref.executeQuery();

           XYChart.Series<String,Integer> dailySellChartData = new XYChart.Series<>();
           dailySellChartData.setName("فروشات روزانه");
           while(re.next()){
               dailySellChartData.getData().add(new XYChart.Data<>(re.getString("ProductPurchaseDate"),Integer.parseInt(re.getString("sumTotal"))));
           }
           dailySellChart.getData().add(dailySellChartData);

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
   public void setDashBoardCardData1(){
       String sql = "select SUM(ProductCount), SUM(TotalProductMoney) from Products";
       con = DatabaseFiles.connectRDBM();
       try{
           pref = con.prepareStatement(sql);
           re = pref.executeQuery();
           if(re.next()){
               totalStrock.setText(re.getString("SUM(ProductCount)") + " کارتن ");
               totalInvest.setText((re.getString("SUM(TotalProductMoney)"))+ " افغانی ");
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
   public void setDashBoardCardData2(){
       String sql = "select SUM(Total), SUM(ProductCount), COUNT(DISTINCT CustomerID) from PurchaseProduct where date(ProductPurchaseDate) = date('now')";
       con = DatabaseFiles.connectRDBM();
       try{
           pref = con.prepareStatement(sql);
           re = pref.executeQuery();
           if(re.next()){
               dailySell.setText(re.getString("SUM(ProductCount)") + " کارتن ");
               dailySellMoney.setText(re.getString("SUM(Total)") + " افغانی ");
               cutomerCount.setText(re.getString("COUNT(DISTINCT CustomerID)") + " نفر ");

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
    private double maxProduct;
    @FXML
    public ObservableList<LoadProductData> getProductNCData(){
        maxProduct = 0.0;
       ObservableList<LoadProductData> data = FXCollections.observableArrayList();
       String large = "SELECT ProductName, ProductCount FROM Products";
       String max = "SELECT MAX(ProductCount) FROM Products";
       con = DatabaseFiles.connectRDBM();
       try{
           pref = con.prepareStatement(large);
           re = pref.executeQuery();
           LoadProductData d;
           while(re.next()){
               d = new LoadProductData(re.getString("ProductName"), re.getString("ProductCount"));
               data.add(d);
           }
           pref = con.prepareStatement(max);
           re = pref.executeQuery();
           while (re.next()){
               maxProduct = re.getDouble("MAX(ProductCount)");
           }
       }catch (Exception e){
           e.printStackTrace();
       }finally {
           try{
               pref.close();
               con.close();
           }catch (Exception e){
               e.printStackTrace();
           }
       }
      return data;
    }
    @FXML
    public void productCountsBarChart(ActionEvent e){
       ObservableList<LoadProductData> data = getProductNCData();
       XYChart.Series<String,Integer> list = new XYChart.Series<>();
       double average = maxProduct/3;
       if(e.getSource() == lowProduct){
           productCountChart.getData().clear();
           list.getData().clear();
           List<String> list1 = new ArrayList<>();
           for(int x = 0; x<data.size(); x++){
               list1 = data.stream().filter(a -> (Integer.parseInt(a.getProductCount()) >= 0 && Integer.parseInt(a.getProductCount()) <= average) ).map(LoadProductData::getProductName).toList();
           }
           for(int x = 0; x<list1.size(); x++){
               int finalX = x;
               List<String> finalList1 = list1;
               var count = data.stream().filter(a -> a.getProductName().equals(finalList1.get(finalX))).map(LoadProductData::getProductCount).findAny().get();
               list.getData().add(new XYChart.Data(list1.get(x),Integer.parseInt(count)));
           }
           productCountChart.getData().add(list);
       }else if(e.getSource() == mediumProduct){
           productCountChart.getData().clear();
           list.getData().clear();
           List<String> list1 = new ArrayList<>();
           for(int x = 0; x<data.size(); x++){
               list1 = data.stream().filter(a -> Integer.parseInt(a.getProductCount()) > average && Integer.parseInt(a.getProductCount()) <= (average+average)).map(LoadProductData::getProductName).toList();
           }
           for(int x = 0; x<list1.size(); x++){
               List<String> finalList = list1;
               int finalX = x;
               var count = data.stream().filter(a -> a.getProductName().equals(finalList.get(finalX))).map(LoadProductData::getProductCount).findAny().get();
               list.getData().add(new XYChart.Data(list1.get(x),Integer.parseInt(count)));
           }
           productCountChart.getData().add(list);
       }else if(e.getSource() == largeProduct){
           productCountChart.getData().clear();
           list.getData().clear();
           List<String> list1 = new ArrayList<>();
           for(int x = 0; x<data.size(); x++){
               list1 = data.stream().filter(a -> Integer.parseInt(a.getProductCount()) > (average+average) && Integer.parseInt(a.getProductCount()) <= maxProduct).map(LoadProductData::getProductName).toList();
           }
           for(int x = 0; x<list1.size(); x++){
               int finalX = x;
               List<String> finalList1 = list1;
               var count = data.stream().filter(a -> a.getProductName().equals(finalList1.get(finalX))).map(LoadProductData::getProductCount).findAny().get();
               list.getData().add(new XYChart.Data(list1.get(x),Integer.parseInt(count)));
           }
           productCountChart.getData().add(list);
       }
    }
    @FXML
    public void generalFormCardData(){
        String sql1 = "select COUNT(InvoiceID), SUM(ProductCount),SUM(TotalProductMoney) FROM Products";
        String sql2 = "SELECT COUNT(InvoiceID) FROM Products WHERE ProductCount = 0";
        String sql3 = "SELECT COUNT(InvoiceID) FROM Products WHERE ProductCount <= 10 and ProductCount > 0";
        String sql4 = "SELECT COUNT(InvoiceID) FROM Products WHERE ProductExpireDate < datetime('now')";
        String sql5 = "SELECT COUNT(EmployeeID) FROM Employee";
        String sql6 = "select ProductName, ProductEntryDate from Products WHERE ID = (select MAX(ID) from Products)";
        String sql7 = "select ProductName, ProductPurchaseDate from PurchaseProduct WHERE ID = (select MAX(ID) from PurchaseProduct)";
        String sql8 = "select ProductName, SUM(ProductCount) from PurchaseProduct Group by ProductName Order BY ProductCount DESC limit 1"; // more sell product

        con = DatabaseFiles.connectRDBM();
        try{
            pref = con.prepareStatement(sql1);
            re = pref.executeQuery();
            if(re.next()){
                generalTotalProduct.setText(re.getString("COUNT(InvoiceID)") + " عدد");
                GproductSum.setText(re.getString("SUM(ProductCount)") + " کارتن");
                GtotalProdMoeny.setText(re.getString("SUM(TotalProductMoney)") + " افغانی");
            }
            pref = con.prepareStatement(sql2);
            re = pref.executeQuery();
            if(re.next()){
                completeFinshProd.setText(re.getString("COUNT(InvoiceID)")+" عدد");
            }
            pref = con.prepareStatement(sql3);
            re = pref.executeQuery();
            if(re.next()){
                nearToendProd.setText(re.getString("COUNT(InvoiceID)") +" عدد");
            }
            pref = con.prepareStatement(sql4);
            re = pref.executeQuery();
            if(re.next()){
                outDateProduct.setText(re.getString("COUNT(InvoiceID)") +" عدد");
            }
            pref = con.prepareStatement(sql5);
            re = pref.executeQuery();
            if(re.next()){
                employeGerneral.setText(re.getString("COUNT(EmployeeID)") + " نفر");
            }
            pref = con.prepareStatement(sql6);
            re = pref.executeQuery();
            if(re.next()){
                lastProdAdd.setText(re.getString("ProductName"));
                lastProdAddTime.setText(re.getString("ProductEntryDate"));
            }
            pref = con.prepareStatement(sql7);
            re = pref.executeQuery();
            if(re.next()){
                lastSell.setText(re.getString("ProductName"));
                lastSellProdTime.setText(re.getString("ProductPurchaseDate"));
            }
            pref = con.prepareStatement(sql8);
            re = pref.executeQuery();
            if(re.next()){
                String prod = re.getString("ProductName");
                if(!prod.equals("null")){
                    moreProdPurchase.setText(prod);
                }else{
                    moreProdPurchase.setText("محصول...");
                }
            }
        }catch (Exception e){
            e.printStackTrace();
        }finally {
            try {
                pref.close();
                re.close();
                con.close();
            }catch (Exception e){
                e.printStackTrace();
            }
        }
    }
    @FXML
    public void generalFormPiechartData(){
       pieChartProductState.getData().clear();
        String sql1 = "select COUNT(InvoiceID) from Products WHERE ProductSate = 'موجود'";
        String sql2 = "select COUNT(InvoiceID) from Products WHERE ProductSate = 'ختم'";
        String sql3 = "select COUNT(InvoiceID) from Products WHERE ProductSate =  'تاریخ تیر'";
        con = DatabaseFiles.connectRDBM();
        try {
            pref = con.prepareStatement(sql1);
            re = pref.executeQuery();
            ObservableList<PieChart.Data> data = FXCollections.observableArrayList();
            if(re.next()){
                data.add(new PieChart.Data("محصولات موحود", re.getInt("COUNT(InvoiceID)")));
            }
            pref = con.prepareStatement(sql2);
            re = pref.executeQuery();
            if(re.next()){
                data.add(new PieChart.Data("محصولات ختم", re.getInt("COUNT(InvoiceID)")));
            }
            pref = con.prepareStatement(sql3);
            re = pref.executeQuery();
            if(re.next()){
                data.add(new PieChart.Data("محصولات تاریخ تیر", re.getInt("COUNT(InvoiceID)")));
            }
            pieChartProductState.setData(data);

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
    public void productIOChartData(ActionEvent event){
        productInputOutput.getData().clear();
        String sql1 = "SELECT * FROM (SELECT ProductEntryDate, SUM(ProductCount) FROM Products GROUP BY ProductEntryDate ORDER BY datetime(ProductEntryDate) DESC LIMIT 10) ORDER BY datetime(ProductEntryDate) ASC";
        String sql2 = "SELECT * FROM (SELECT ProductPurchaseDate, SUM(ProductCount) FROM PurchaseProduct GROUP BY ProductPurchaseDate ORDER BY datetime(ProductPurchaseDate) DESC LIMIT 10) ORDER BY datetime(ProductPurchaseDate) ASC";
        XYChart.Series<String, Integer> data1 = new XYChart.Series<>();
        data1.setName("ورودی محصولات");
        XYChart.Series<String, Integer> data2 = new XYChart.Series<>();
        data2.setName("خروجی محصولات");
        con = DatabaseFiles.connectRDBM();
        try{
            if(event.getSource().equals(productInCheck)) {
                pref = con.prepareStatement(sql2);
                re = pref.executeQuery();
                while(re.next()){
                    data2.getData().add(new XYChart.Data<>(re.getString("ProductPurchaseDate"), re.getInt("SUM(ProductCount)")));
                }
                productInputOutput.getData().clear();
                productInputOutput.getData().add(data2);
            }else if(event.getSource().equals(productOutCheck)) {
                pref = con.prepareStatement(sql1);
                re = pref.executeQuery();
                while(re.next()){
                    data1.getData().add(new XYChart.Data<>(re.getString("ProductEntryDate"), re.getInt("SUM(ProductCount)")));
                }
                productInputOutput.getData().clear();
                productInputOutput.getData().add(data1);
            }

        }catch (Exception e){
            e.printStackTrace();
        }finally{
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
   public ObservableList<ConsumTable> consumTableData(){
       ObservableList<ConsumTable> data = FXCollections.observableArrayList();
       con = DatabaseFiles.connectRDBM();
       String sql = "SELECT * FROM Consume";
       try{
           pref = con.prepareStatement(sql);
           re = pref.executeQuery();
           ConsumTable d;
           while(re.next()){
               d = new ConsumTable(re.getString("ID"), re.getString("ConsumeName"), re.getString("ConsumeCount"));
               data.add(d);
           }
       }catch (Exception e){
           e.printStackTrace();
       }finally {
           try{
               pref.close();
               pref.close();
               con.close();
           }catch (Exception e){
               e.printStackTrace();
           }
       }
       return data;
   }
   @FXML
   public void loadConsumerDataToTable(){
       ObservableList<ConsumTable> data = consumTableData();

       consumName_col.setCellValueFactory(new PropertyValueFactory<>("consumName"));
       consumeCount_col.setCellValueFactory(new PropertyValueFactory<>("consumeCount"));

       consumeTable.setItems(data);
   }
   @FXML
   public void addConsum(){
       String sql = "INSERT INTO Consume (ConsumeName, ConsumeCount) VALUES(?,?)";
       String checkState = "SELECT * FROM Consume where ConsumeName = ?";
       con = DatabaseFiles.connectRDBM();
       try{
            pref = con.prepareStatement(sql);
            if(consumeName.getText().isEmpty() || consumCount.getText().isEmpty()){
                loadAlert("پیام خطا","لطفا معلومات را کامل وارد کنید!",error);
            }else{
                String str = consumCount.getText().trim();
                boolean isTrue = false;
                for(int x = 0; x<str.length(); x++){
                    if(Character.isLetter(str.charAt(x))){
                        isTrue = true;
                    }
                }
                if(isTrue){
                    loadAlert("پیام خطاَ","لطفاَ معلومات را درست وارد کنید!",error);
                }else{
                    PreparedStatement pref1 = con.prepareStatement(checkState);
                    pref1.setString(1, consumeName.getText());
                    ResultSet re1 = pref1.executeQuery();
                    if(re1.next()){
                        loadAlert("پیام خطاَ","مصرف ذیل قبلاُن اظافه شده!",error);
                    }else{
                        pref.setString(1, consumeName.getText());
                        pref.setString(2, consumCount.getText());
                        pref.executeUpdate();

                        loadAlert("پیام کامیابیَ","معلومات شما به کامیابی ذخیره گردید!",sucess);
                        loadConsumerDataToTable();
                        clearConsumerForm();
                    }
                     pref1.close();
                     re1.close();
                }
            }
       }catch (Exception e){
           e.printStackTrace();
       }finally {
          try{
              pref.close();
              con.close();
          }catch (Exception e){
              e.printStackTrace();
          }
       }
   }
   @FXML
   public void clearConsumerForm(){
       consumeName.clear();
       consumCount.clear();
       consumeID = null;
   }
   private String consumeID;
   @FXML
   public void selectCosumeTable(){
       ConsumTable data = consumeTable.getSelectionModel().getSelectedItem();
       consumeID = data.getConsumID();
       consumeName.setText(data.getConsumName());
       consumCount.setText(data.getConsumeCount());
   }
   @FXML
   public void updateConsume(){
       String sql = "UPDATE Consume SET ConsumeName =?, ConsumeCount =? WHERE ID = ?";
       con =DatabaseFiles.connectRDBM();
       try{
           pref = con.prepareStatement(sql);
           if(consumeName.getText().isEmpty() || consumCount.getText().isEmpty()){
               loadAlert("پیام خطا","لطفا یک مصرف را از جدول انتخاب کنید!",error);
           }else {
               String str = consumCount.getText().trim();
               boolean isTrue = false;
               for (int x = 0; x < str.length(); x++) {
                   if (Character.isLetter(str.charAt(x))) {
                       isTrue = true;
                   }
               }
               if (isTrue) {
                   loadAlert("پیام خطاَ", "لطفاَ معلومات را درست وارد کنید!", error);
               } else {
                   pref.setString(1,consumeName.getText());
                   pref.setString(2,consumCount.getText());
                   pref.setString(3,consumeID);
                   pref.executeUpdate();

                   loadConsumerDataToTable();
                   clearConsumerForm();
               }
           }
       }catch (Exception e){
           e.printStackTrace();
       }finally {
           try{
               pref.close();
               con.close();
           }catch (Exception e){
               e.printStackTrace();
           }
       }
   }
   @FXML
   public void deleteCosume(){
       String sql = "DELETE FROM Consume WHERE ID = ?";
       con = DatabaseFiles.connectRDBM();
       try{
           pref = con.prepareStatement(sql);
           if(consumeName.getText().isEmpty() || consumCount.getText().isEmpty()){
               loadAlert("پیام خطا","لطفا یک مصرف را از جدول انتخاب کنید!",error);
           }else{
               loadConfirmationAlert("ایا میخواهید این مصرف را حذف کنید؟");
               if(confirmationResponse.equals("okay")){
                   pref.setString(1,consumeID);
                   pref.executeUpdate();

                   loadConsumerDataToTable();
                   clearConsumerForm();
               }else if(confirmationResponse.equals("no")){
                   loadAlert("پیام خطا","حذف کردن لغوه گردید.",error);
               }
           }
       }catch (Exception e){
           e.printStackTrace();
       }finally {
           try{
               pref.close();
               con.close();
           }catch (Exception e){
               e.printStackTrace();
           }
       }
   }
   @FXML
   public void setConsumeFormCardData(){
       String sql = "select SUM(ConsumeCount) from Consume";
       String sql1 = "select SUM(EmpSalary) from Employee";
       con = DatabaseFiles.connectRDBM();
       try{
           pref = con.prepareStatement(sql);
           re = pref.executeQuery();
           if(re.next()){
               otherConsumLabel.setText(re.getString("SUM(ConsumeCount)") + " افغانی ");
           }
           pref = con.prepareStatement(sql1);
           re = pref.executeQuery();
           if(re.next()){
               customerSalaru.setText(re.getString("SUM(EmpSalary)") + " افغانی ");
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

   private final ObservableList<PurchaseTable> reportData = FXCollections.observableArrayList();
   @FXML
   public void generateReport(){
       reportData.clear();
       String startEndDate = "select * from PurchaseProduct WHERE ProductPurchaseDate BETWEEN ? AND ?";
       String nametype = "select * from PurchaseProduct WHERE ProductPurchaseDate BETWEEN ? AND ? AND ProductName = ? AND ProductType = ?";
       con = DatabaseFiles.connectRDBM();
       try{
           if(reportName_Check.isSelected()){
               if(ReProdName.getSelectionModel().isEmpty() || REproductType.getSelectionModel().isEmpty()
               || ReStartDate.getValue() == null || ReEndDate.getValue() == null){
                   loadAlert("پیام خطا","لطفا معلومات را کامل وارد کنید!",error);
               }else{
                   if((ReStartDate.getValue().isAfter(ReEndDate.getValue()))){
                       loadAlert("پیام خطاَ", "لطفاَ معلومات را درست وارد کنید!", error);
                   }else{
                       pref = con.prepareStatement(nametype);
                       pref.setString(1, ReStartDate.getValue().toString());
                       pref.setString(2,ReEndDate.getValue().toString());
                       pref.setString(3,ReProdName.getSelectionModel().getSelectedItem());
                       pref.setString(4, REproductType.getSelectionModel().getSelectedItem());
                       re = pref.executeQuery();
                       PurchaseTable data;
                       while(re.next()){
                           data = new PurchaseTable(re.getString("ID"),re.getString("CustomerID"),re.getString("InvoiceID"),
                                   re.getString("ProductName"),re.getString("ProductType"),re.getString("PurchasePrice"),
                                   re.getString("ProductPurchaseDate"), re.getString("ProductCount"), re.getString("Total"));
                           reportData.add(data);
                       }
                       setReportDataToTable();
                       setReportChartData();
                       pref.close();
                       re.close();
                   }
               }
           }else{
               if(ReStartDate.getValue() == null || ReEndDate.getValue() == null){
                   loadAlert("پیام خطا","لطفا معلومات را کامل وارد کنید!",error);
               }else{
                   if((ReStartDate.getValue().isAfter(ReEndDate.getValue()))){
                       loadAlert("پیام خطاَ", "لطفاَ معلومات را درست وارد کنید!", error);
                   }else{
                       pref = con.prepareStatement(startEndDate);
                       pref.setString(1, ReStartDate.getValue().toString());
                       pref.setString(2,ReEndDate.getValue().toString());
                       re = pref.executeQuery();
                       PurchaseTable data;
                       while(re.next()){
                           data = new PurchaseTable(re.getString("ID"),re.getString("CustomerID"),re.getString("InvoiceID"),
                                   re.getString("ProductName"),re.getString("ProductType"),re.getString("PurchasePrice"),
                                   re.getString("ProductPurchaseDate"), re.getString("ProductCount"), re.getString("Total"));
                           reportData.add(data);
                       }
                       setReportDataToTable();
                       setReportChartData();
                       pref.close();
                       re.close();
                   }
               }
           }
       }catch (Exception e){
           e.printStackTrace();
       }
   }
   @FXML
   public void setReportChartData(){
       XYChart.Series<String,Integer> chartData = new XYChart.Series<>();
       chartData.getData().clear();
       ReportChart.getData().clear();
      var v = reportData.stream().map(PurchaseTable::getName).distinct().toList();
      for(int x = 0; x<v.size(); x++){
          int finalX = x;
          var g = reportData.stream().filter(n -> n.getName().equals(v.get(finalX))).map(n -> Integer.parseInt(n.getCount())).reduce(0, Integer::sum);
          chartData.getData().add(new XYChart.Data<>(v.get(x),g));
      }
       ReportChart.getData().add(chartData);
   }
   @FXML
   public void setReportDataToTable(){
       recus_id.setCellValueFactory(new PropertyValueFactory<>("cutomerID"));
       reProd_id.setCellValueFactory(new PropertyValueFactory<>("InvoiceID"));
       reProd_name.setCellValueFactory(new PropertyValueFactory<>("name"));
       repProd_type.setCellValueFactory(new PropertyValueFactory<>("type"));
       reProd_price.setCellValueFactory(new PropertyValueFactory<>("price"));
       repProd_count.setCellValueFactory(new PropertyValueFactory<>("count"));
       repPtod_date.setCellValueFactory(new PropertyValueFactory<>("date"));
       repProd_total.setCellValueFactory(new PropertyValueFactory<>("total"));

       ReportTable.setItems(reportData);
   }
   @FXML
   public void getReportProductNames(){
        if(!trunOnBarCode.isSelected()){
            String sql = "SELECT * FROM Products WHERE ProductType = ?";
            con = DatabaseFiles.connectRDBM();
            try{
                pref = con.prepareStatement(sql);
                pref.setString(1,REproductType.getSelectionModel().getSelectedItem());
                re = pref.executeQuery();
                ObservableList<String> list = FXCollections.observableArrayList();
                while(re.next()) {
                    list.add(re.getString("ProductName"));
                }
                ReProdName.setItems(list);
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
    }
    @FXML
    public void trunOnReport(){
       if(reportName_Check.isSelected()){
           REproductType.setDisable(false);
           ReProdName.setDisable(false);
       }else{
           REproductType.setDisable(true);
           ReProdName.setDisable(true);
       }
    }
    @Override
    public void initialize(URL location, ResourceBundle resources) {
       setDashBoardCardData1();
       setDashBoardCardData2();
       setDashBoardChartData();
       setDailySellChartData();
       createClock();
       generateCustomerID();
       pageName_label.setText("صفحه : مدریتی گدام");
       //setSpinnerValue(0);
       toolTips();
   }
}



