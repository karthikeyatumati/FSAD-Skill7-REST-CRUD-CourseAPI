package com.university.courses;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class CoursesApplication {

    public static void main(String[] args) {
        SpringApplication.run(CoursesApplication.class, args);
        System.out.println("\n========================================");
        System.out.println("  University Course Management API");
        System.out.println("  URL: http://localhost:8080");
        System.out.println("========================================");
        System.out.println("  CRUD Endpoints:");
        System.out.println("  POST   /courses          - Add course");
        System.out.println("  GET    /courses          - Get all");
        System.out.println("  GET    /courses/{id}     - Get by ID");
        System.out.println("  PUT    /courses/{id}     - Update");
        System.out.println("  DELETE /courses/{id}     - Delete");
        System.out.println("  GET    /courses/search/{title} - Search");
        System.out.println("========================================\n");
    }
}
