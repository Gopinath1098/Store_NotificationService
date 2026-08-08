package com.store.notification.service;

import com.sendgrid.Response;
import com.store.notification.dto.OrderTemplateDTO;
import com.sendgrid.Method;
import com.sendgrid.Request;
import com.sendgrid.SendGrid;
import com.sendgrid.helpers.mail.Mail;
import com.sendgrid.helpers.mail.objects.Content;
import com.sendgrid.helpers.mail.objects.Email;
import com.store.notification.dto.PaymenTemplatetDTO;
import com.store.notification.entity.NotificationOrder;
import com.store.notification.entity.NotificationPayment;
import com.store.notification.repository.NotificationOrderRepo;
import com.store.notification.repository.NotificationPaymentRepo;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.io.IOException;


@Service
@Slf4j
public class NotificationService {

    private final SendGrid sendGrid;

    private final NotificationOrderRepo repo;

    private final NotificationPaymentRepo payrepo;

    @Value("${notification.email.enabled}")
    private boolean emailEnabled;

    @Value("${email.id}")
    private String email_id;

    public NotificationService(
            @Value("${sendgrid.api-key}") String apiKey, NotificationOrderRepo repo,NotificationPaymentRepo payrepo) {

        if (apiKey==null || apiKey == "local" || apiKey.isBlank()) {
            this.sendGrid = null;
            log.info("SendGrid is disabled.");
        } else {
            this.sendGrid = new SendGrid(apiKey);
            log.info("SendGrid initialized.");
        }
        this.repo = repo;
        this.payrepo = payrepo;
    }


    public void sendOrderConfirmation(OrderTemplateDTO event)
            throws IOException {
        if(emailEnabled){

            log.info("Sending email id: {}",email_id);

            Email from = new Email(email_id);

            Email to = new Email(event.getCustomerEmail());

            String subject = "Order Confirmation";

            String status = event.getOrderStatus();

            Content content = null;

            if(status.equalsIgnoreCase("created")) {
                content = new Content(
                        "text/plain",
                        "Hi "
                                + event.getCustomerName()
                                + ",\n\n"
                                + "Your order "
                                + event.getOrderId()
                                + " has been placed successfully.\n");

            }else{
                content = new Content(
                        "text/plain",
                        "Hi "
                                + event.getCustomerName()
                                + ",\n\n"
                                + "Your order "
                                + event.getOrderId()
                                + " has been placed Completed.\n"
                                + "Thanks for Shopping with us!");

                }

            Mail mail = new Mail(from, subject, to, content);

            Request request = new Request();

            request.setMethod(Method.POST);

            request.setEndpoint("mail/send");

            request.setBody(mail.build());

            Response response = sendGrid.api(request);

            log.info("Mail Trigger with status code: "+response.getStatusCode());
        }else log.info("Mail Trigger is disabled");
    }


    public void sendPaymentConfirmation(PaymenTemplatetDTO event)
            throws IOException {
        if(emailEnabled){

            log.info("Sending email id: {}",email_id);

            Email from = new Email(email_id);

            Email to = new Email(event.getCustomerEmail());

            String subject = "Payment Confirmation";

            Content content = new Content(
                    "text/plain",
                    "Hi "
                            + event.getCustomerName()
                            + ",\n\n"
                            + "Your Payment for Order with"
                            + event.getOrderId()
                            + " has been placed successfully.\n");

            Mail mail = new Mail(from, subject, to, content);

            Request request = new Request();

            request.setMethod(Method.POST);

            request.setEndpoint("mail/send");

            request.setBody(mail.build());

            Response response = sendGrid.api(request);

            log.info("Mail Trigger with status code: "+response.getStatusCode());
        }else log.info("Mail Trigger is disabled");
    }

    public void addNotificationOrderDetails(OrderTemplateDTO orderDTO){

        NotificationOrder entity = new NotificationOrder();

        entity.setOrderId(orderDTO.getOrderId());

        entity.setAmount(orderDTO.getTotalPrice());

        repo.saveAndFlush(entity);

        log.info("{}",entity);

        log.info("Succefully added the details in Database");

    }

    public void addNotificationPaymentDetails(PaymenTemplatetDTO paymentDTO){

        NotificationPayment entity = new NotificationPayment();

        entity.setPaymentId(paymentDTO.getPaymentId());

        entity.setOrderId(paymentDTO.getOrderId());

        entity.setAmount(paymentDTO.getAmount());

        entity.setCustomerEmail(paymentDTO.getCustomerEmail());

        entity.setPaymentMethod(paymentDTO.getPaymentMethod());

        payrepo.saveAndFlush(entity);

        log.info("{}",entity);

        log.info("Succefully added the details in Database");

    }

    public String getOrderDetails(String orderid){
        return repo.findById(orderid).orElseThrow(()->new RuntimeException("OrderId not Found")).toString();
    }

    public String getPaymentDetails(String paymentid){
        return payrepo.findById(paymentid).orElseThrow(()->new RuntimeException("paymentId not Found")).toString();
    }

}