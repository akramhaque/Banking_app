package com.banking;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@SuppressWarnings("unused")
@SpringBootApplication
@RestController
public class Bankingappapplication1Application {

    public static void main(String[] args) {
        SpringApplication.run(Bankingappapplication1Application.class, args);
    }
    @GetMapping("/")
    public String home() {
        return "✅ Banking App is running! Use /api endpoints.";
    }


}
