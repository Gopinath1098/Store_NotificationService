package com.store.notification.controller;


import com.store.notification.dto.PaymenTemplatetDTO;
import com.store.notification.service.NotificationService;
import com.store.notification.dto.OrderTemplateDTO;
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

    @GetMapping("/order/{id}")
    public ResponseEntity<String> getNotificationOrderDetails(@PathVariable String id){
        return ResponseEntity.ok(notificationService.getOrderDetails(id));
    }

    @PostMapping("/email/order")
    public ResponseEntity<String> sendEmail(
            @Valid @RequestBody OrderTemplateDTO event) throws IOException {

        notificationService.addNotificationOrderDetails(event);

        notificationService.sendOrderConfirmation(event);

        return ResponseEntity.ok("Notification sent successfully");
    }

    @GetMapping("/payment/{id}")
    public ResponseEntity<String> getNotificationPaymentDetails(@PathVariable String id){
        return ResponseEntity.ok(notificationService.getPaymentDetails(id));
    }

    @PostMapping("/email/payment")
    public ResponseEntity<String> sendEmail(
            @Valid @RequestBody PaymenTemplatetDTO event) throws IOException {

        notificationService.addNotificationPaymentDetails(event);

        notificationService.sendPaymentConfirmation(event);

        return ResponseEntity.ok("Notification sent successfully");
    }
}