package com.jarurat.chatbot.controller;

import com.jarurat.chatbot.model.ChatbotResponse;
import com.jarurat.chatbot.model.WhatsAppMessage;
import com.jarurat.chatbot.service.ChatbotService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

/**
 * REST Controller exposing the /webhook endpoint.
 * Simulates receiving WhatsApp messages via POST requests.
 */
@RestController
@RequestMapping("/webhook")
public class WebhookController {

    private static final Logger logger = LoggerFactory.getLogger(WebhookController.class);

    private final ChatbotService chatbotService;

    public WebhookController(ChatbotService chatbotService) {
        this.chatbotService = chatbotService;
    }

    /**
     * POST /webhook
     * Accepts a JSON body simulating a WhatsApp message and returns a chatbot reply.
     *
     * Sample request body:
     * {
     *   "from": "919876543210",
     *   "message": "Hi",
     *   "timestamp": "2026-03-25T10:00:00"
     * }
     */
    @PostMapping
    public ResponseEntity<ChatbotResponse> receiveMessage(@RequestBody WhatsAppMessage incomingMessage) {
        logger.info("🔔 Webhook triggered from: {}", incomingMessage.getFrom());

        String reply = chatbotService.processMessage(incomingMessage);

        ChatbotResponse response = new ChatbotResponse(
                "success",
                incomingMessage.getFrom(),
                reply,
                incomingMessage.getMessage()
        );

        return ResponseEntity.ok(response);
    }

    /**
     * GET /webhook
     * Health check / verification endpoint (mimics WhatsApp webhook verification).
     */
    @GetMapping
    public ResponseEntity<String> verifyWebhook(@RequestParam(value = "hub.challenge", required = false) String challenge) {
        logger.info("🔍 Webhook verification request received");
        if (challenge != null) {
            return ResponseEntity.ok(challenge);
        }
        return ResponseEntity.ok("WhatsApp Chatbot Webhook is active and running! ✅");
    }
}
