package com.microservice.mail.repositories;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import com.microservice.mail.models.EmailModel;

public interface EmailRepository extends JpaRepository<EmailModel, UUID> {
    
}
