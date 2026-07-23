package com.microservice.SellerService.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController

public class SellerController {

    @GetMapping("/hello")
    public String hello() {
        return "Hello Seller";
    }
}
