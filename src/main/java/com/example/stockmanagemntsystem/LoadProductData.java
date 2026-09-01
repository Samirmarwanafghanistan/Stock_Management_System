package com.example.stockmanagemntsystem;

public class LoadProductData {
    private String invoiceID;
    private String productName;
    private String productType;
    private String buyPrice;
    private String purchasePrice;
    private String productCreateDate;
    private String productExpiryDate;
    private String productEntryDate;
    private String productCount;
    private String productSums;
    private String productState;
    private String barCodePath;
    private String productImage;

    public LoadProductData(String invoiceID, String productName, String productType, String buyPrice, String purchasePrice, String productCreateDate, String productExpiryDate, String productEntryDate, String productCount, String productSums, String productState, String barCodePath, String productImage) {
        this.invoiceID = invoiceID;
        this.productName = productName;
        this.productType = productType;
        this.buyPrice = buyPrice;
        this.purchasePrice = purchasePrice;
        this.productCreateDate = productCreateDate;
        this.productExpiryDate = productExpiryDate;
        this.productEntryDate = productEntryDate;
        this.productCount = productCount;
        this.productSums = productSums;
        this.productState = productState;
        this.barCodePath = barCodePath;
        this.productImage = productImage;
    }
    public LoadProductData(String productName, String productCount){
        this.productName = productName;
        this.productCount=productCount;
    }
    public String getInvoiceID() {
        return invoiceID;
    }
    public String getProductName() {
        return productName;
    }
    public String getProductType() {
        return productType;
    }
    public String getBuyPrice() {
        return buyPrice;
    }
    public String getPurchasePrice() {
        return purchasePrice;
    }
    public String getProductCreateDate() {
        return productCreateDate;
    }
    public String getProductExpiryDate() {
        return productExpiryDate;
    }
    public String getProductEntryDate() {
        return productEntryDate;
    }
    public String getProductCount() {
        return productCount;
    }
    public String getProductSums() {
        return productSums;
    }
    public String getProductState() {
        return productState;
    }
    public String getBarCodePath() {
        return barCodePath;
    }
    public String getProductImage() {
        return productImage;
    }
}
