package org.example.currencytrackerapi.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")

public class HelloControler {
    @GetMapping("/hello")
    public String sayHello() {
        return "Hello! Currency Tracker API is running successfully!";
    }
}
