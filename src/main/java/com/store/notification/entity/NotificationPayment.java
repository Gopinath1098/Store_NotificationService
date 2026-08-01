package com.store.notification.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import org.hibernate.annotations.UpdateTimestamp;
import org.hibernate.annotations.UuidGenerator;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name="paymentNotification")
@Data
public class NotificationPayment {

    @Id
    @GeneratedValue
    @UuidGenerator
    private String paymentId;

    @NotNull
    private String orderId;

    @Email
    private String customerEmail;

    private BigDecimal amount;

    @NotBlank
    private String paymentMethod;

    @UpdateTimestamp
    private LocalDateTime paymentTime;

}
