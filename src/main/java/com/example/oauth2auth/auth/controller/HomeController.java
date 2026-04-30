package com.example.oauth2auth.auth.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HomeController {
    
    @GetMapping("/hello")
    public String hello() {
        return "Welcome to the Home Page!";
    }

    @GetMapping("/hellosecured")
    public String helloSecured() {
        return "Welcome to the Admin Page!";
    }

}   
