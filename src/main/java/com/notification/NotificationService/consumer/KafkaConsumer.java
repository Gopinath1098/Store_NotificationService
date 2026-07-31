package com.notification.NotificationService.consumer;

import com.notification.NotificationService.Service.NotificationService;
import com.notification.NotificationService.event.OrderPlacedEvent;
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
    public void consume(OrderPlacedEvent event) throws IOException {

        log.info("Received Event");

        log.info("{}",event);

        emailService.sendOrderConfirmation(event);

    }

}
