
package com.ofm.hrassistant;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class HrAssistantApplication {

    public static void main(String[] args) {
        SpringApplication.run(HrAssistantApplication.class, args);

        System.out.println("==========================================");
        System.out.println("   OFM HR Assistant Chatbot Started");
        System.out.println("   URL: http://localhost:8080");
        System.out.println("==========================================");
    }
}