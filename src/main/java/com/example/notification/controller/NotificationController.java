package com.example.notification.controller;

import com.example.notification.model.NotificationMessage;
import com.example.notification.service.NotificationListener;
import com.example.notification.service.NotificationProducer;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/notifications")
@CrossOrigin(origins = "*")
public class NotificationController {

    private final NotificationListener notificationListener;
    private final NotificationProducer notificationProducer;


    public NotificationController(NotificationListener notificationListener,NotificationProducer notificationProducer) {
        this.notificationListener = notificationListener;
        this.notificationProducer = notificationProducer;
    }

    // ✅ Get all notifications received from Kafka
    @GetMapping
    public List<NotificationMessage> getAllNotifications() {
        return notificationListener.getNotifications();
    }

    // ✅ Clear stored notifications (for testing)
    @DeleteMapping("/clear")
    public String clearNotifications() {
        notificationListener.clearNotifications();
        return "All notifications cleared successfully.";
    }

    // ✅ Simple test endpoint
    @PostMapping("/send")
    public String sendMessage(@RequestParam String message) {
        notificationProducer.sendNotification(message);
        return "✅ Message sent to Kafka: " + message;
    }
}
