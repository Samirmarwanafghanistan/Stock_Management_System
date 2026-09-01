package com.example.stockmanagemntsystem;

public class PurchaseTable {
    private String ID;
    private String cutomerID;
    private final String InvoiceID;
    private final String name;
    private final String type;
    private final String price;
    private final String count;
    private final String date;
    private final String total;

    public PurchaseTable(String InvoiceID,String name, String type, String price, String date,String count,  String total) {
        this.InvoiceID=InvoiceID;
        this.name = name;
        this.type = type;
        this.price = price;
        this.count = count;
        this.date = date;
        this.total = total;
    }
    public PurchaseTable(String ID,String cutomerID,String InvoiceID,String name, String type, String price, String date,String count,  String total) {
        this.cutomerID=cutomerID;
        this.InvoiceID=InvoiceID;
        this.name = name;
        this.type = type;
        this.price = price;
        this.count = count;
        this.date = date;
        this.total = total;
    }
    public String getID(){return  ID;}
    public String getCutomerID(){return  cutomerID;}
    public String getInvoiceID(){ return InvoiceID; }

    public String getName() {
        return name;
    }

    public String getType() {
        return type;
    }

    public String getPrice() {
        return price;
    }

    public String getCount() {
        return count;
    }

    public String getDate() {
        return date;
    }

    public String getTotal() {
        return total;
    }
}
