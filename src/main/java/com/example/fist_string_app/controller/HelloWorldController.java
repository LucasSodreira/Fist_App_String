package com.example.fist_string_app.controller;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.fist_string_app.domain.User;
import com.example.fist_string_app.service.HelloWorldService;


@RestController
@RequestMapping("/hello")
public class HelloWorldController {

    @Autowired
    private HelloWorldService helloWorldService;

    @GetMapping
    public String helloWorld(){
        return helloWorldService.getHelloWorldMessage("Lucas");
    }

    @PostMapping("/{id}")
    public String HelloWorldPost(@PathVariable String id, @RequestBody User body) {
        return id + " Hello " + body.getName() + ", your email is " + body.getEmail() + ".";
    }
    
}
