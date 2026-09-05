package com.store.notification.config;

import org.apache.kafka.clients.admin.NewTopic;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.config.TopicBuilder;

@Configuration
public class KafkaConfig {

    @Bean
    public NewTopic orderNotificationTopic() {
        return TopicBuilder
                .name("order-notification")
                .partitions(3)
                .replicas(1)
                .build();
    }

    @Bean
    public NewTopic paymentNotificationTopic() {
        return TopicBuilder
                .name("payment-notification")
                .partitions(3)
                .replicas(1)
                .build();
    }

    @Bean
    public NewTopic updateNotificationTopic() {
        return TopicBuilder
                .name("update-notification")
                .partitions(3)
                .replicas(1)
                .build();
    }

}
