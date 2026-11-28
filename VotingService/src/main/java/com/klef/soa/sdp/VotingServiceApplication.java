package com.klef.soa.sdp;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication
@EnableFeignClients
public class VotingServiceApplication {

    public static void main(String[] args) {

        SpringApplication.run(VotingServiceApplication.class, args);
        System.out.println("Voting Service is running bro..!!");
    }
}