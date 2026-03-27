package com.jarurat.chatbot.service;

import com.jarurat.chatbot.model.WhatsAppMessage;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ChatbotServiceTest {

    private ChatbotService chatbotService;

    @BeforeEach
    void setUp() {
        chatbotService = new ChatbotService();
    }

    @Test
    void testHiReturnsHello() {
        WhatsAppMessage msg = new WhatsAppMessage("919876543210", "Hi", "2026-03-25T10:00:00");
        String reply = chatbotService.processMessage(msg);
        assertTrue(reply.toLowerCase().contains("hello"));
    }

    @Test
    void testByeReturnsGoodbye() {
        WhatsAppMessage msg = new WhatsAppMessage("919876543210", "Bye", "2026-03-25T10:00:00");
        String reply = chatbotService.processMessage(msg);
        assertTrue(reply.toLowerCase().contains("goodbye") || reply.toLowerCase().contains("bye"));
    }

    @Test
    void testCaseInsensitivity() {
        WhatsAppMessage msg = new WhatsAppMessage("919876543210", "HI", "2026-03-25T10:00:00");
        String reply = chatbotService.processMessage(msg);
        assertTrue(reply.toLowerCase().contains("hello"));
    }

    @Test
    void testUnknownMessageReturnsDefault() {
        WhatsAppMessage msg = new WhatsAppMessage("919876543210", "random text xyz", "2026-03-25T10:00:00");
        String reply = chatbotService.processMessage(msg);
        assertNotNull(reply);
        assertFalse(reply.isBlank());
    }

    @Test
    void testEmptyMessageHandled() {
        WhatsAppMessage msg = new WhatsAppMessage("919876543210", "", "2026-03-25T10:00:00");
        String reply = chatbotService.processMessage(msg);
        assertNotNull(reply);
    }
}
