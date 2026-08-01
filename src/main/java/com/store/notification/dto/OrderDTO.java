package com.store.notification.dto;

import lombok.Data;

@Data
    public class OrderDTO {
        private String orderId;
        private String customerEmail;
        private String customerName;
        private String OrderStatus;
        private double totalPrice;
    }