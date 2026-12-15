package com.example.demo.interservice;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.service.CustomerProducer;

@RestController
@RequestMapping("/events")
public class CustomerEventController {

    private final CustomerProducer producer;

    public CustomerEventController(CustomerProducer producer) {
        this.producer = producer;
    }

    @PostMapping("/send")
    public String sendEvent() {

        producer.sendMessage(
            "Customer Registered Successfully"
        );

        return "Kafka Event Sent";
    }}