package com.spring.jila;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.Async;
import org.springframework.scheduling.annotation.EnableAsync;

@EnableAsync
@SpringBootApplication
public class JilaApplication {

    public static void main(String[] args) {
        SpringApplication.run(JilaApplication.class, args);
    }

}
