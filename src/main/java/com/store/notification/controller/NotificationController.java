package com.store.notification.controller;


import com.store.notification.dto.PaymentDTO;
import com.store.notification.service.NotificationService;
import com.store.notification.dto.OrderDTO;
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

    @PostMapping("/email/order")
    public ResponseEntity<String> sendEmail(
            @Valid @RequestBody OrderDTO event) throws IOException {

        notificationService.sendOrderConfirmation(event);

        return ResponseEntity.ok("Notification sent successfully");
    }

    @PostMapping("/email/payment")
    public ResponseEntity<String> sendEmail(
            @Valid @RequestBody PaymentDTO event) throws IOException {

        notificationService.sendPaymentConfirmation(event);

        return ResponseEntity.ok("Notification sent successfully");
    }
}