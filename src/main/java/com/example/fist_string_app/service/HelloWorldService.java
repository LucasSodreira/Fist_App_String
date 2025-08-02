package com.example.fist_string_app.service;

import org.springframework.stereotype.Service;

@Service
public class HelloWorldService {

    public String getHelloWorldMessage(String name) {
        return "Hello World!" + name;
    }
}
