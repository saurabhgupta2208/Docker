package com.mini.agent.controllers;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/users")
public class Test {

    @GetMapping("/test")
    public String  gettest(){ //http://localhost:8080/agent/api/users/test
        return "test";
    }
}
