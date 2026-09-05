package com.store.notification.dto;

    import lombok.AllArgsConstructor;
    import lombok.Data;
    import lombok.NoArgsConstructor;

    import java.math.BigDecimal;

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    public class PaymenTemplatetDTO {

        private String paymentId;
        private String orderId;
        private String customerName;
        private String customerEmail;

        private BigDecimal amount;
        private String paymentMethod;

        // SUCCESS, FAILED
        private String paymentStatus;
    }