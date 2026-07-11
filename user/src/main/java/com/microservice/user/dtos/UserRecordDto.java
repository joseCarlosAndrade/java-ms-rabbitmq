package com.microservice.user.dtos;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Builder;

@Builder
public record UserRecordDto(
    @NotBlank String name, // not null
    @NotBlank @Email String email // not null and valid email
) {
    
}
