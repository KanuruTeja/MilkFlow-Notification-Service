package com.example.notification.model;

public class NotificationMessage {
    private String title;
    private String message;
    private String recipient;

    public NotificationMessage() {}

    public NotificationMessage(String title, String message, String recipient) {
        this.title = title;
        this.message = message;
        this.recipient = recipient;
    }

    // Getters and setters
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public String getMessage() { return message; }
    public void setMessage(String message) { this.message = message; }
    public String getRecipient() { return recipient; }
    public void setRecipient(String recipient) { this.recipient = recipient; }
}
