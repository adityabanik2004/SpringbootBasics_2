package com.example.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1")
public class DemoController {

    @GetMapping
    public String sayHello() {
        return "<h2>Hello World</h2>";
    }
    @GetMapping("bye")
    public String sayHello2() {
        return "<h2>Bye Bye</h2>";
    }

}