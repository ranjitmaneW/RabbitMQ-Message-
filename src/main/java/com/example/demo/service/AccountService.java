package com.example.demo.service;

import org.springframework.stereotype.Service;

@Service
public class AccountService {
	
	
    public String getAccount(int id) {

        return "Account ID: " + id
                + " | Balance: 50000";
    }
	

}
