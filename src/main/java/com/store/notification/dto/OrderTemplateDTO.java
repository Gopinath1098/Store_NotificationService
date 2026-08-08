package com.store.notification.dto;

import lombok.Data;

@Data
public class OrderTemplateDTO {
    private String orderId;
    private String customerEmail;
    private String customerName;
    private String orderStatus;
    private double totalPrice;
}