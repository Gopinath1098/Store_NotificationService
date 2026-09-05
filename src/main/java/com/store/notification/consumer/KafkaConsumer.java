package com.store.notification.consumer;

import com.store.notification.dto.PaymenTemplatetDTO;
import com.store.notification.service.NotificationService;
import com.store.notification.dto.OrderTemplateDTO;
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
            topics = "${notification.topics.order-notification}")
    public void consume(OrderTemplateDTO event) throws IOException {

        log.info("Received Event");

        log.info("{}",event);

        emailService.addNotificationOrderDetails(event);

        emailService.sendOrderConfirmation(event);

    }

    @KafkaListener(
            topics = "${notification.topics.payment-notification}")
    public void consume(PaymenTemplatetDTO event) throws IOException {

        log.info("Received Event");

        log.info("{}",event);

        emailService.addNotificationPaymentDetails(event);

        emailService.sendPaymentConfirmation(event);

    }

    @KafkaListener(
            topics = "${notification.topics.update-notification}")
    public void consumeupdate(PaymenTemplatetDTO event) throws IOException {

        log.info("Received Event");

        log.info("{}",event);

        emailService.addNotificationPaymentDetails(event);

        emailService.sendPaymentConfirmation(event);

    }

}
