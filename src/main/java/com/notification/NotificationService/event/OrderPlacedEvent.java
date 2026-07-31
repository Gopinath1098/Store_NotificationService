package com.notification.NotificationService.event;

import lombok.Data;

@Data
public class OrderPlacedEvent {
    private String orderId;
    private String customerEmail;
    private String customerName;
    private String productName;
    private int quantity;
    private double totalPrice;
}