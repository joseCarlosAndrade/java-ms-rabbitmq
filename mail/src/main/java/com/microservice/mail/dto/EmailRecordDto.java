package com.microservice.mail.dto;


import java.util.UUID;

import lombok.Builder;

@Builder
public record EmailRecordDto(
    UUID userId,
    String emailTo,
    String subject,
    String text
) {
    
}
