package com.example.book;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class InstanceController {

    @Value("${spring.application.name}")
    private String appName;

    // We can also inject HOSTNAME env var if running in Docker
    @Value("${HOSTNAME:localhost}")
    private String hostname;

    @GetMapping("/instance")
    public String getInstanceId() {
        return appName + " running on " + hostname;
    }
}
