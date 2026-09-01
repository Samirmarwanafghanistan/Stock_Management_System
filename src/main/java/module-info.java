module com.example.stockmanagemntsystem {
    requires javafx.controls;
    requires javafx.fxml;
    requires org.xerial.sqlitejdbc;
    requires animatefx;
    requires java.sql;
    requires barcode;

    opens com.example.stockmanagemntsystem to javafx.fxml;
    exports com.example.stockmanagemntsystem;

}