package com.example.leminhhuy_j2ee_b5.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class OrderController {

    @GetMapping("/order")
    public String orderPage() {
        return "Order page: only USER role can access this endpoint.";
    }
}
