package com.microservice.user.services;

import org.springframework.stereotype.Service;

import com.microservice.user.models.UserModel;
import com.microservice.user.producer.EmailProducer;
import com.microservice.user.repositories.UserRepository;

import jakarta.transaction.Transactional;

@Service
public class UserService {
    final UserRepository userRepository;

    final EmailProducer emailProducer;

    public UserService(UserRepository userRepository, EmailProducer emailProducer) {
        this.userRepository = userRepository;
        this.emailProducer = emailProducer;
    }

    // transactional keeps all operation in a single transaction
    @Transactional
    public UserModel save(UserModel userModel) {
        var returnedUserModel = this.userRepository.save(userModel);
        emailProducer.publishMessageEmail(userModel);
        
        return returnedUserModel;
    }
}
