package com.jarurat.chatbot.service;

import com.jarurat.chatbot.model.WhatsAppMessage;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.Map;

/**
 * Core chatbot logic: maps incoming messages to predefined replies.
 */
@Service
@Slf4j
public class ChatbotService {

    // Immutable reply map
    private static final Map<String, String> REPLY_MAP = Map.ofEntries(
            Map.entry("hi", "Hello! 👋 How can I help you today?"),
            Map.entry("hello", "Hello! 👋 How can I help you today?"),
            Map.entry("bye", "Goodbye! 👋 Have a great day!"),
            Map.entry("goodbye", "Goodbye! 👋 Take care!"),
            Map.entry("help", "I can assist you! Try: Hi, Hello, Bye, Hours, Location, Contact"),
            Map.entry("hours", "Mon-Sat, 9 AM to 6 PM IST."),
            Map.entry("location", "We are in India. Visit: www.jaruratcare.com"),
            Map.entry("contact", "Email: support@jaruratcare.com"),
            Map.entry("thanks", "You're welcome! 😊"),
            Map.entry("thank you", "You're welcome! 😊")
    );

    public String processMessage(WhatsAppMessage incomingMessage) {

        log.info("Incoming | From: {} | Message: {}",
                incomingMessage.getFrom(),
                incomingMessage.getMessage());

        String message = incomingMessage.getMessage();

        if (message == null || message.isBlank()) {
            return "Empty message. Please try again!";
        }

        return REPLY_MAP.getOrDefault(
                message.trim().toLowerCase(),
                "I didn't understand that. Type 'Help'."
        );
    }
}