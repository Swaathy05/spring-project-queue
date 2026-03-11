package com.waitless.smartqueue;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * STEP 1 - This is where the app STARTS
 * 
 * When you run this file:
 *   → Spring Boot wakes up
 *   → Tomcat server starts on port 8080
 *   → All your APIs are ready to use
 *   → H2 database is created automatically
 * 
 * Visit: http://localhost:8080
 */
@SpringBootApplication
public class SmartQueueApplication {

    public static void main(String[] args) {
        SpringApplication.run(SmartQueueApplication.class, args);
        System.out.println("====================================");
        System.out.println("  WaitLess SmartQueue is RUNNING!");
        System.out.println("  Visit: http://localhost:8080");
        System.out.println("  H2 Console: http://localhost:8080/h2-console");
        System.out.println("====================================");
    }
}