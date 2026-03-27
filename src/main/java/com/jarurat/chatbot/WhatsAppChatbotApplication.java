package com.jarurat.chatbot;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class WhatsAppChatbotApplication {

    public static void main(String[] args) {
        SpringApplication.run(WhatsAppChatbotApplication.class, args);
        System.out.println("==========================================");
        System.out.println("  WhatsApp Chatbot Server Started!");
        System.out.println("  POST http://localhost:8080/webhook");
        System.out.println("==========================================");
    }
}
