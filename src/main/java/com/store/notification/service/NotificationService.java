package com.store.notification.service;

import com.sendgrid.Response;
import com.store.notification.dto.OrderDTO;
import com.sendgrid.Method;
import com.sendgrid.Request;
import com.sendgrid.SendGrid;
import com.sendgrid.helpers.mail.Mail;
import com.sendgrid.helpers.mail.objects.Content;
import com.sendgrid.helpers.mail.objects.Email;
import com.store.notification.entity.Notification;
import com.store.notification.repository.NotificationRepo;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.springframework.stereotype.Service;

import java.io.IOException;


@Service
@Slf4j
public class NotificationService {

    private final SendGrid sendGrid;

    private final NotificationRepo repo;

    public NotificationService(
            @Value("${sendgrid.api-key}") String apiKey, NotificationRepo repo) {

        this.sendGrid = new SendGrid(apiKey);
        log.info("{}",apiKey);
        this.repo = repo;
    }

    public void sendOrderConfirmation(OrderDTO event)
            throws IOException {

        Email from = new Email("smartgopi2917@gmail.com");

        Email to = new Email(event.getCustomerEmail());

        String subject = "Order Confirmation";

        Content content = new Content(
                "text/plain",
                "Hi "
                        + event.getCustomerName()
                        + ",\n\n"
                        + "Your order "
                        + event.getOrderId()
                        + " has been placed successfully.\n");

        Mail mail = new Mail(from, subject, to, content);

        Request request = new Request();

        request.setMethod(Method.POST);

        request.setEndpoint("mail/send");

        request.setBody(mail.build());

        Response response = sendGrid.api(request);

        log.info("Mail Trigger with status code: "+response.getStatusCode());

    }

    public void addNotificationDetails(OrderDTO orderDTO){

        Notification entity = new Notification();

        entity.setOrderId(orderDTO.getOrderId());

        entity.setAmount(orderDTO.getTotalPrice());

        repo.saveAndFlush(entity);

        log.info("{}",entity);

        log.info("Succefully added the details in Database");

    }

}