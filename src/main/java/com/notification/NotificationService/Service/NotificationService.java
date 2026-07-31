package com.notification.NotificationService.Service;

import com.notification.NotificationService.dto.NotificationDTO;
import com.notification.NotificationService.event.OrderPlacedEvent;
import com.sendgrid.Method;
import com.sendgrid.Request;
import com.sendgrid.SendGrid;
import com.sendgrid.helpers.mail.Mail;
import com.sendgrid.helpers.mail.objects.Content;
import com.sendgrid.helpers.mail.objects.Email;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.io.IOException;


@Service
@Slf4j
public class NotificationService {

    private final SendGrid sendGrid;

    public NotificationService(
            @Value("${sendgrid.api-key}") String apiKey) {

        this.sendGrid = new SendGrid(apiKey);
    }

    public void sendOrderConfirmation(OrderPlacedEvent event)
            throws IOException {

        Email from = new Email("noreply@cloudoms.com");

        Email to = new Email(event.getCustomerEmail());

        String subject = "Order Confirmation";

        Content content = new Content(
                "text/plain",
                "Hi "
                        + event.getCustomerName()
                        + ",\n\n"
                        + "Your order "
                        + event.getOrderId()
                        + " has been placed successfully.\n"
                        + "Product : "
                        + event.getProductName()
                        + "\nQuantity : "
                        + event.getQuantity());

        Mail mail = new Mail(from, subject, to, content);

        Request request = new Request();

        request.setMethod(Method.POST);

        request.setEndpoint("mail/send");

        request.setBody(mail.build());

        sendGrid.api(request);

    }

}