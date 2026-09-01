package com.example.stockmanagemntsystem;

public class LoadEmployeeData {
    private String employeeID;
    private String empName;
    private String empFatherName;
    private String empType;
    private String empPhoneName;
    private String empAddress;
    private String empEntryDate;
    private String empSalary;
    private String empBarCode;
    private String empImage;

    public LoadEmployeeData(String employeeID, String empName, String empFatherName, String empType, String empPhoneName, String empAddress, String empEntryDate, String empSalary, String empBarCode, String empImage) {
        this.employeeID = employeeID;
        this.empName = empName;
        this.empFatherName = empFatherName;
        this.empType = empType;
        this.empPhoneName = empPhoneName;
        this.empAddress = empAddress;
        this.empEntryDate = empEntryDate;
        this.empSalary = empSalary;
        this.empBarCode  = empBarCode;
        this.empImage = empImage;
    }

    public String getEmpBarCode() {
        return empBarCode;
    }

    public String getEmpImage() {
        return empImage;
    }

    public String getEmployeeID() {
        return employeeID;
    }

    public String getEmpName() {
        return empName;
    }

    public String getEmpFatherName() {
        return empFatherName;
    }

    public String getEmpType() {
        return empType;
    }

    public String getEmpPhoneName() {
        return empPhoneName;
    }

    public String getEmpAddress() {
        return empAddress;
    }

    public String getEmpEntryDate() {
        return empEntryDate;
    }

    public String getEmpSalary() {
        return empSalary;
    }
}
