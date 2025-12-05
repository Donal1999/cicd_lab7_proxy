package com.example.cicd_lab7_proxyservice;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication
@EnableFeignClients
public class CicdLab7ProxyServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(CicdLab7ProxyServiceApplication.class, args);
    }

}
