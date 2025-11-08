package com.example.notification.dto;

public class NotificationMessage {
    private String eventType;
    private String sender;
    private String details;

    // Getters & Setters
    public String getEventType() { return eventType; }
    public void setEventType(String eventType) { this.eventType = eventType; }

    public String getSender() { return sender; }
    public void setSender(String sender) { this.sender = sender; }

    public String getDetails() { return details; }
    public void setDetails(String details) { this.details = details; }
}
