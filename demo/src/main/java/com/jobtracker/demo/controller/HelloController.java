package com.jobtracker.demo.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {

    @GetMapping("/Hello")
    public String sayHello(){
        return "Learning Spring Boot + Building the project!";
    }
}
