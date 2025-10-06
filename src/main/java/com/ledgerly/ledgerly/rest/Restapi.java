package com.ledgerly.ledgerly.rest;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;


@RestController
public class Restapi {
    @GetMapping("/")
    public String getMethodName() {
        return "Hello World";
    }
    @GetMapping("/Hello")
    public String getHello() {
        return "Hello from Ledgerly";
    }
    
}
