package com.sg.pmexporter.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/pmexporter")
public class PMexporterController {

    @GetMapping("/ping")
    public String ping() {
        return "pong pm exporter";
    }
}
