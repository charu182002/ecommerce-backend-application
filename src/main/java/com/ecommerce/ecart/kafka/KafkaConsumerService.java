package com.ecommerce.ecart.kafka;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

import com.ecommerce.ecart.service.EmailService;

@Service
public class KafkaConsumerService {

    private final EmailService emailService;

    public KafkaConsumerService(EmailService emailService) {
        this.emailService = emailService;
    }

    @KafkaListener(topics = "order-topic", groupId = "order-group")
    public void consumeOrderCreatedEvent(String message) {

        System.out.println("Message Received : " + message);

        emailService.sendOrderConfirmation(
                "charumathi2971@gmail.com",
                12345L
        );
    }
}