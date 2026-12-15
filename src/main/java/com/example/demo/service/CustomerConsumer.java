package com.example.demo.service;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class CustomerConsumer {
	
	
	

    @KafkaListener(
        topics = "customer-topic",
        groupId = "notification-group"
    )
    public void receiveMessage(String message) {

        System.out.println(
            "Kafka Message: " + message
        );
    }
	

}
