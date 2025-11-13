package com.carparts;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class CarpartsApplication {
    public static void main(String[] args) {
        SpringApplication.run(CarpartsApplication.class, args);
        System.out.println("=== Car Parts Backend Started ===");
        System.out.println("✅ Server running on: http://localhost:1230");
        System.out.println("✅ API available at: http://localhost:1230/api/orders");
        System.out.println("✅ Test endpoint: http://localhost:1230/test");
        System.out.println("✅ Health check: http://localhost:1230/health");
    }
}