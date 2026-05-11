package com.umang.eurekaserver11052026;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.netflix.eureka.server.EnableEurekaServer;

@SpringBootApplication
@EnableEurekaServer
public class EurekaServer11052026Application {

    public static void main(String[] args) {
        SpringApplication.run(EurekaServer11052026Application.class, args);
    }

}
