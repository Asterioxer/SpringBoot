package com.scadiva.simpleWebApp.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController                 //@Controller + @ResponseBody  or @RestController(handles REST API's
public class HomeController {

    @RequestMapping("/")
    //@ResponseBody
    public String greet() {
        System.out.println("I'm here...");
        return "Welcome to Scadiva's World!!!";
    }

    @RequestMapping("/about")
    public String about() {
        return "We don't teach, we Learn!!!!";
    }
}
