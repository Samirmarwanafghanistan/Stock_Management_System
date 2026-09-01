package com.example.stockmanagemntsystem;

import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class DatabaseFiles {
      private static final String userHome = System.getProperty("user.home");
      private static final String database = "jdbc:sqlite:D:\\StockManagementSystem\\Database\\ProjectMainDatabase.db";
      private static final String UsersDatabase = "CREATE TABLE IF NOT EXISTS Users (" +
              "ID INTEGER UNIQUE PRIMARY KEY, \n" +
              "UserName TEXT(100), \n" +
              "UserPassword TEXT(50), \n" +
              "AccountType TEXT(10), \n" +
              "Question TEXT(50), \n" +
              "Answer TEXT(100), \n" +
              "Approved TEXT(10), \n" +
              "Status TEXT(20), \n" +
              "DateCreated TEXT(50), \n" +
              "Image TEXT(500)" +
              ")";
      private static final String ProductTable = "CREATE TABLE IF NOT EXISTS Products (" +
              "ID INTEGER UNIQUE PRIMARY KEY, \n" +
              "InvoiceID TEXT(500), \n" +
              "ProductName TEXT(100), \n" +
              "ProductType TEXT(100), \n" +
              "BuyPrice TEXT(100), \n" +
              "PurchasePrice TEXT(100), \n" +
              "ProductCreateDate TEXT(20), \n" +
              "ProductExpireDate TEXT(20), \n" +
              "ProductEntryDate TEXT(20), \n" +
              "ProductCount TEXT(100), \n" +
              "ProductSums TEXT(100), \n" +
              "TotalProductMoney TEXT(100), \n" +
              "ProductSate TEXT(50), \n" +
              "BarCodePath TEXT(500), \n" +
              "ImagePath TEXT(500) )";
      private final static String purchaseProductTable = "CREATE TABLE IF NOT EXISTS PurchaseProduct (" +
              "ID INTEGER UNIQUE PRIMARY KEY, \n" +
              "CustomerID TEXT(500)," +
              "InvoiceID TEXT(500), \n" +
              "ProductName TEXT(100), \n" +
              "ProductType TEXT(100), \n" +
              "PurchasePrice TEXT(100), \n" +
              "ProductPurchaseDate TEXT(20), \n" +
              "ProductCount TEXT(100), \n" +
              "Total TEXT(100))";
      private static final String EmployTable = "CREATE TABLE IF NOT EXISTS Employee (" +
              "ID INTEGER UNIQUE PRIMARY KEY, \n" +
              "EmployeeID TEXT(500), \n" +
              "EmpName TEXT(100), \n" +
              "EmpFatherName TEXT(100), \n" +
              "EmpType TEXT(50), \n" +
              "EmpPhoneNum TEXT(20), \n" +
              "EmpAddress TEXT(500), \n" +
              "EmpEnteryDate TEXT(20), \n" +
              "EmpSalary TEXT(100), \n" +
              "EmpBarCode TEXT(500), \n" +
              "EmpImage TEXT(500) )";
      private static final String Consumes = "CREATE TABLE IF NOT EXISTS Consume (" +
              "ID INTEGER UNIQUE PRIMARY KEY, \n" +
              "ConsumeName TEXT(500), \n" +
              "ConsumeCount TEXT(100) )";
      public static Connection connectRDBM(){
            try{
                  Class.forName("org.sqlite.JDBC");
                  Connection con = DriverManager.getConnection(database);
                  Statement st = con.createStatement();
                  st.execute(UsersDatabase);
                  st.execute(ProductTable);
                  st.execute(purchaseProductTable);
                  st.execute(EmployTable);
                  st.execute(Consumes);

                  return con;
            }catch(Exception e){
                  e.printStackTrace();
            }
            return null;
      }

}
