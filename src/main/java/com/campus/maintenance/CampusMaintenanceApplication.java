package com.campus.maintenance;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication(scanBasePackages = "com.campus.maintenance")
public class CampusMaintenanceApplication {
    public static void main(String[] args) {
        SpringApplication.run(CampusMaintenanceApplication.class, args);
    }
}
