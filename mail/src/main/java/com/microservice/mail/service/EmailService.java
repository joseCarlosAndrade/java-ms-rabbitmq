package com.microservice.mail.service;

import java.time.LocalDateTime;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.MailException;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

import com.microservice.mail.enums.StatusEmail;
import com.microservice.mail.models.EmailModel;
import com.microservice.mail.repositories.EmailRepository;

import jakarta.transaction.Transactional;

@Service
public class EmailService {
    final EmailRepository emailRepository;
    final JavaMailSender javaMailSender;

    public EmailService(EmailRepository emailRepository, JavaMailSender javaMailSender) {
        this.emailRepository = emailRepository;
        this.javaMailSender = javaMailSender;
    }

    @Value("${spring.mail.username}")
    private String mailFrom;

    @Transactional
    public EmailModel sendEmail(EmailModel emailModel) {
        try {
            emailModel.setSendDateEmail(LocalDateTime.now());
            emailModel.setEmailFrom(mailFrom);
            
            SimpleMailMessage mailMesasge = new SimpleMailMessage();

            mailMesasge.setTo(emailModel.getEmailTo());
            mailMesasge.setSubject(emailModel.getSubject());
            mailMesasge.setText(emailModel.getText());

            javaMailSender.send(mailMesasge);
            emailModel.setStatusEmail(StatusEmail.SENT);
            
        } catch (MailException e) {
            emailModel.setStatusEmail(StatusEmail.ERROR);
        }

        return emailRepository.save(emailModel);
    }
}