package com.cie2.q2;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@SpringBootApplication
@RestController
public class DevopsCie2Q2Application {

    public static void main(String[] args) {
        SpringApplication.run(DevopsCie2Q2Application.class, args);
    }

    @GetMapping("/")
    public String home() {
        return "<h1>CI/CD Pipeline - Docker Swarm with Cron Trigger (Q2)</h1>";
    }
}
