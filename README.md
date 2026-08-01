# Store_NotificationService

## Overview

The Notification Service listens to Kafka events and sends notifications to customers.

## Features

- Send order confirmation
- Send thank you message
- Send payment confirmation
- Store notification history

## Tech Stack

- Java 17
- Spring Boot 3.2.5
- Spring Kafka
- SendGrid API for Notifications
- Azure SQL

## Kafka Topics
order-notification
payment-notification

### Consumes

- order-created
- order-completed
- payment-success
- payment-failed

## Database

- order_notification
- payment_notification

## Run

```bash
mvn spring-boot:run
mvn clean install -DskipTests ##unit testing planned will take in future
```

## Swagger Docs for Insights
- below is for local development
- https://localhost:4444/swagger-ui/index.html
