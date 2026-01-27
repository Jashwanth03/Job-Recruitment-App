package com.jobportal.backend.dto;



import java.time.LocalDateTime;

public record JobResponseDto(
        Long id,
        String title,
        String location,
        String recruiterName,
        LocalDateTime createdAt

) { }
