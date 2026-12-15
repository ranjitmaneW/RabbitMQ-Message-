package com.example.demo.interservice;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

@RestController
@RequestMapping("/customers")
public class CustomerController {

    @Autowired
    private RestTemplate restTemplate;

    @GetMapping("/account/{id}")
    public String getCustomerAccount(@PathVariable int id) {

        String url =
            "http://localhost:8081/accounts/" + id;

        return restTemplate.getForObject(
            url, String.class
        );
    }}