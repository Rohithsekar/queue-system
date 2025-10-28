package com.rohi.model;

import lombok.Builder;

@Builder
public record APIResponse(String status, String message, Object data) {
}
