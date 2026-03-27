package com.jarurat.chatbot.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Incoming WhatsApp message payload.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class WhatsAppMessage {

    @JsonProperty("from")
    private String from;

    @JsonProperty("message")
    private String message;

    @JsonProperty("timestamp")
    private String timestamp;
}