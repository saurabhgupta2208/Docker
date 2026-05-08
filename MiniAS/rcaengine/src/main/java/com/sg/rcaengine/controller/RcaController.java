package com.sg.rcaengine.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/rca")
public class RcaController {

    @GetMapping("/ping")
    public String ping() {
        return "pong";
    }
}
