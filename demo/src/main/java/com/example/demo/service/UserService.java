package com.example.demo.service;

import org.springframework.stereotype.Service;
import com.example.demo.logger.AppLogger;

@Service
public class UserService {

    private final AppLogger logger = AppLogger.getInstance();

    public String addUser(String name) {
        logger.log("Adding user: " + name);
        return "User " + name + " added successfully!";
    }

    public String getUser(String name) {
        logger.log("Fetching user: " + name);
        return "User details for " + name;
    }
}
