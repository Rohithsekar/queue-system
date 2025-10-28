package com.rohi.model;

import lombok.Builder;

import java.time.Instant;
import java.util.Map;

@Builder
public record MessagePayload(
        //identity & state
        String messageId,
        Instant timestamp,
        String state,
        int deliveryAttempts,

        //routing & metadata
        String topic, // High-level category for routing
        String messageType, // Specific event type
        String correlationId, // For tracing
        Map<String, String> headers, // Custom metadata

        //payload, the actual message content
        String content) {
}
