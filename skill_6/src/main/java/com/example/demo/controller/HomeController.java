package com.example.demo.controller;

import com.example.demo.model.User;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
public class HomeController {

    @GetMapping("/home")
    @ResponseBody
    public String home() {
        return "Welcome to Spring MVC Controller";
    }

    @GetMapping("/user-info")
    @ResponseBody
    public User getUser() {
        return new User(1, "RAMA");
    }
}
