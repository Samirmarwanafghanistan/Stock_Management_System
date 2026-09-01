package com.example.stockmanagemntsystem;

public class ConsumTable {
    private String consumID;
    private String consumName;
    private String consumeCount;
    public ConsumTable(String cosumeID, String consumName, String consumeCount){
        this.consumID=cosumeID;
        this.consumName=consumName;
        this.consumeCount=consumeCount;
    }

    public String getConsumID() {
        return consumID;
    }

    public String getConsumName() {
        return consumName;
    }

    public String getConsumeCount() {
        return consumeCount;
    }
}
