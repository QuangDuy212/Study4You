package com.englishskillstudio;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

@SpringBootApplication
@EnableJpaAuditing
public class Study4YouApplication {

    public static void main(String[] args) {
        SpringApplication.run(Study4YouApplication.class, args);
    }
}
