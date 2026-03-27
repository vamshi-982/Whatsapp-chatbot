package com.jarurat.chatbot.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Response sent back after processing a WhatsApp message.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ChatbotResponse {

    @JsonProperty("status")
    private String status;

    @JsonProperty("to")
    private String to;

    @JsonProperty("reply")
    private String reply;

    @JsonProperty("originalMessage")
    private String originalMessage;
}