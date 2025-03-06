package com.example.technospacce;

public class Request {
    private String senderName;
    private String senderUsername;
    private String receiverName;
    private String receiverUsername;
    private String role;
    private String notes;
    private String endDate;

    // Constructors, getters, and setters
    public Request() {
        // Default constructor required for Firestore deserialization
    }

    public Request(String senderName, String senderUsername, String receiverName, String receiverUsername, String role, String notes, String endDate) {
        this.senderName = senderName;
        this.senderUsername = senderUsername;
        this.receiverName = receiverName;
        this.receiverUsername = receiverUsername;
        this.role = role;
        this.notes = notes;
        this.endDate = endDate;
    }

    public String getSenderName() {
        return senderName;
    }

    public void setSenderName(String senderName) {
        this.senderName = senderName;
    }

    public String getSenderUsername() {
        return senderUsername;
    }

    public void setSenderUsername(String senderUsername) {
        this.senderUsername = senderUsername;
    }

    public String getReceiverName() {
        return receiverName;
    }

    public void setReceiverName(String receiverName) {
        this.receiverName = receiverName;
    }

    public String getReceiverUsername() {
        return receiverUsername;
    }

    public void setReceiverUsername(String receiverUsername) {
        this.receiverUsername = receiverUsername;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }

    public String getEndDate() {
        return endDate;
    }

    public void setEndDate(String endDate) {
        this.endDate = endDate;
    }
}
