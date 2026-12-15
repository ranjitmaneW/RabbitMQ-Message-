package com.example.demo.service;

import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class CustomerProducer {

	
	
	
	
	

    private final KafkaTemplate<String, String> kafkaTemplate;

    public CustomerProducer(
            KafkaTemplate<String, String> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    public void sendMessage(String message) {

        kafkaTemplate.send(
            "customer-topic",
            message
        );
    }
	
	
	
	
	
	
}
