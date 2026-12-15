package com.example.demo.interservice;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.service.CustomerRabbitProducer;

@RestController
@RequestMapping("/rabbit")
public class RabbitController {

    private final CustomerRabbitProducer producer;

    public RabbitController(CustomerRabbitProducer producer) {
        this.producer = producer;
    }

    @PostMapping("/send")
    public String sendMessage() {

        producer.sendMessage(
            "Welcome Rahul"
        );

        return "RabbitMQ Message Sent";
    }}