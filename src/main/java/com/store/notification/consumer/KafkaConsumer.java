package com.store.notification.consumer;

import com.store.notification.service.NotificationService;
import com.store.notification.dto.OrderDTO;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

import java.io.IOException;

@Service
@Slf4j
public class KafkaConsumer {

    private final NotificationService emailService;

    public KafkaConsumer(NotificationService emailService) {
        this.emailService = emailService;
    }

    @KafkaListener(
            topics = "order-notification",
            groupId = "notification-group"
    )
    public void consume(OrderDTO event) throws IOException {

        log.info("Received Event");

        log.info("{}",event);

        emailService.addNotificationOrderDetails(event);

        emailService.sendOrderConfirmation(event);

    }

}
