package com.notification.NotificationService.Controller;


import com.notification.NotificationService.Service.NotificationService;
import com.notification.NotificationService.event.OrderPlacedEvent;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;

@RestController
@RequestMapping("/api/notifications")
public class NotificationController {

    private final NotificationService notificationService;

    public NotificationController(NotificationService notificationService) {
        this.notificationService = notificationService;
    }

    @PostMapping("/email")
    public ResponseEntity<String> sendEmail(
            @Valid @RequestBody OrderPlacedEvent event) throws IOException {

        notificationService.sendOrderConfirmation(event);

        return ResponseEntity.ok("Notification sent successfully");
    }
}