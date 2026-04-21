package com.session12_bai01;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@SpringBootApplication
@RestController
public class Session12Bai01Application {

    public static void main(String[] args) {
        SpringApplication.run(Session12Bai01Application.class, args);
    }

    @GetMapping("/start")
    public String start() {
        return "Hospital Web Service is ready on Embedded Tomcat!";
    }
}
