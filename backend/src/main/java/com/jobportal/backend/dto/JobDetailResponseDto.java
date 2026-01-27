package com.jobportal.backend.dto;

import java.time.LocalDateTime;

public record JobDetailResponseDto(
        Long id,
        String title,
        String description,
        String location,
        String recruiterName,
        LocalDateTime createdAt
) {

}
