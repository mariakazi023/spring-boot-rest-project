package com.example.kursservis;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

@SpringBootApplication
//@EntityScan("model")
@EnableDiscoveryClient
public class KursServisApplication {

    public static void main(String[] args) {
        SpringApplication.run(KursServisApplication.class, args);
    }

}
