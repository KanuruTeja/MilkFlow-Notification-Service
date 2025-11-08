package com.example.notification.service;

import com.example.notification.model.NotificationMessage;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class NotificationListener {

    private final List<NotificationMessage> notifications = new ArrayList<>();

    @KafkaListener(topics = "milk-updates", groupId = "notification-group")
    public void listen(NotificationMessage message) {
        System.out.println("📢 New Notification Received:");
        System.out.println("Title: " + message.getTitle());
        System.out.println("Message: " + message.getMessage());
        System.out.println("Recipient: " + message.getRecipient());

        notifications.add(message);
    }

    // 🧩 Add these two methods for your controller
    public List<NotificationMessage> getNotifications() {
        return new ArrayList<>(notifications);
    }

    public void clearNotifications() {
        notifications.clear();
    }
}

