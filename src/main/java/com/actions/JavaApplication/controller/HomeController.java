package com.actions.JavaApplication.controller;

import com.actions.JavaApplication.service.HomeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HomeController {

    @Autowired
    private HomeService homeService;

    @GetMapping("/home")
    public String home() {
        return homeService.getWelcomeMessage();
    }

    @GetMapping("/address")
    public String getAddress() {
        return homeService.getAddress();
    }
}
