package com.ecommerce.ecart.service;

import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class EmailService {

    private final JavaMailSender mailSender;

    public EmailService(JavaMailSender mailSender) {
        this.mailSender = mailSender;
    }

    public void sendOrderConfirmation(String to, Long orderId) {

        SimpleMailMessage message = new SimpleMailMessage();

        message.setTo(to);
        message.setSubject("Order Confirmation - #" + orderId);
        message.setText(
                "Hi,\n\n" +
                "Your order #" + orderId + " has been successfully placed.\n\n" +
                "Thank you for shopping with us!"
        );

        mailSender.send(message);
    }
}