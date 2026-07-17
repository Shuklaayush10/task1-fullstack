package com.maincrafts.task1;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class Task1Application {

    public static void main(String[] args) {
        SpringApplication.run(Task1Application.class, args);
        System.out.println("\n Server started! Open http://localhost:8080 in your browser.\n");
    }

}
