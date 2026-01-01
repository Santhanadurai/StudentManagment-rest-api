package com.springbootstartapi.student_management_restapi_crud;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;

@SpringBootApplication
@ComponentScan (basePackages = {"model", "Repository", "Service"})

public class App {
    public static void main(String[] args) {
       SpringApplication.run(App.class, args);
       System.out.println(" Student Management API is running.....");
    }
}



