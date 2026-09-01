package com.example.stockmanagemntsystem;

public class LoadUserAccounts {
    private final String username;
    private final String userPassword;
    private final String accoutType;
    private final String quetion;
    private final String answer;
    private final String approved;
    private final String status;
    private final String dateCreated;
    private final String imageUrl;
    public LoadUserAccounts(String username, String userPassword, String accoutType, String quetion, String answer, String approved, String status, String dateCreated, String imageUrl) {
        this.username = username;
        this.userPassword = userPassword;
        this.accoutType = accoutType;
        this.quetion = quetion;
        this.answer = answer;
        this.approved = approved;
        this.status = status;
        this.dateCreated = dateCreated;
        this.imageUrl = imageUrl;
    }
    public String getUsername() {
        return username;
    }
    public String getUserPassword() {
        return userPassword;
    }
    public String getAccoutType() {
        return accoutType;
    }
    public String getQuetion() {
        return quetion;
    }
    public String getAnswer() {
        return answer;
    }
    public String getApproved() {
        return approved;
    }
    public String getStatus() {
        return status;
    }
    public String getDateCreated() {
        return dateCreated;
    }
    public String getImageUrl() {
        return imageUrl;
    }
}
