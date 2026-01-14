package com.jobportal.backend.dto;

import java.time.LocalDateTime;


//DTO --> Data Transfer object ---- sends Data to Client
public record ApplicationResponseDto( //Immutable
        Long applicationId,
        Long jobId,
        Long userId,
        String status,
        LocalDateTime appliedAt
) {
}
