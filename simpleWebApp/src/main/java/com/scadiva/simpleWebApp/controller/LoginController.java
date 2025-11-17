package com.scadiva.simpleWebApp.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class LoginController {


    @RequestMapping("/login")
    public String login() {
        return "Logging in.....";
    }
}

//The front controller sees all the request mappings and makes sure all are in place