package com.demo.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class TestController {

    @GetMapping("/public")
    public String publicApi() {
        return "This is public API";
    }

    @GetMapping("/secure")
    public String secureApi() {
        return "This is secure API";
    }
}
