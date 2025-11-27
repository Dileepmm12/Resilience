package com.example.resilience_microservice;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@EnableFeignClients
@SpringBootApplication
public class ResilienceMicroserviceApplication {

    public static void main(String[] args) {
        SpringApplication.run(ResilienceMicroserviceApplication.class, args);
    }
}
