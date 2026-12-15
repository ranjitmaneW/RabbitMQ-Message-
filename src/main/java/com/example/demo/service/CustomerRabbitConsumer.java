package com.example.demo.service;

import org.springframework.stereotype.Service;
import org.springframework.amqp.rabbit.annotation.RabbitListener;

@Service
public class CustomerRabbitConsumer {

    @RabbitListener(queues = "customer-queue")
    public void receiveMessage(String message) {

        System.out.println(
            "RabbitMQ Message: " + message
        );
    }
}