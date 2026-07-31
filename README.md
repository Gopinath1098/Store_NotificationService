# Store_NotificationService

## Overview

The Notification Service listens to Kafka events and sends notifications to customers.

## Features

- Send order confirmation
- Send payment confirmation
- Send thank you message
- Store notification history

## Tech Stack

- Java 17
- Spring Boot 3.2.5
- Spring Kafka
- Azure SQL

## Kafka Topics

### Consumes

- order-created
- payment-success
- payment-failed

## Database

- notification

## Run

```bash
mvn spring-boot:run
```

