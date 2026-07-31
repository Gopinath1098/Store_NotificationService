package com.store.notification.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class PaymentDTO {

    private String paymentId;
    private String orderId;
    private String customerId;
    private String customerName;
    private String customerEmail;

    private BigDecimal amount;
    private String paymentMethod;

    // SUCCESS, FAILED
    private String paymentStatus;

    private LocalDateTime paymentTime;
}