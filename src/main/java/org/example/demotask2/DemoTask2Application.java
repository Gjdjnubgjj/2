package org.example.demotask2;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
public class DemoTask2Application {
    public static void main(String[] args) {
        SpringApplication.run(DemoTask2Application.class, args);
    }

}



