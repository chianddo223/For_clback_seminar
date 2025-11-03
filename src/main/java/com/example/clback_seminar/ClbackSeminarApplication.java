package com.example.clback_seminar;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableJpaAuditing
public class ClbackSeminarApplication {

    public static void main(String[] args) {
        SpringApplication.run(ClbackSeminarApplication.class, args);
    }

}
