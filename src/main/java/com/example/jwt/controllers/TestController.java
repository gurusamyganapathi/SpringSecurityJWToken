package com.example.jwt.controllers;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class TestController {

    @GetMapping("/verification")
    public String ping() {
        return "Verification done - its working";
    }
}
