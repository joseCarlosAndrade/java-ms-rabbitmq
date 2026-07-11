package com.microservice.user.controllers;

import org.springframework.web.bind.annotation.RestController;

import com.microservice.user.dtos.UserRecordDto;
import com.microservice.user.models.UserModel;
import com.microservice.user.services.UserService;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;


@RestController
public class UserController {   
    final UserService userService;

    UserController(UserService userService) {
        this.userService = userService;
    }
    
    @PostMapping("/user")
    public ResponseEntity<UserModel> saveUser(@RequestBody @Valid UserRecordDto userRecordDto) { // valid is jakarta validation to validate the data when it arrives
        UserModel userModel = UserModel.builder()
            .name(userRecordDto.name())
            .email(userRecordDto.email())
            .build();

        // or BeanUtils to convert is
        // BeanUtils.copyProperties(userRecordDto, userModel);


        
        return ResponseEntity.status(HttpStatus.CREATED).body(userService.save(userModel));
    }
    
} 
