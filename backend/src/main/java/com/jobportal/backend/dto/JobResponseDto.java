package com.jobportal.backend.dto;



import java.time.LocalDateTime;

public record JobResponseDto(
        Long id,
        String title,
        String description,
        String location,
        LocalDateTime createdAt,
        Long createdById, //instead of user entity here ... Because Entity will be Leaked
        String recruiterName
) { }
