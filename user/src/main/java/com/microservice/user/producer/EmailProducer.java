package com.microservice.user.producer;

import com.microservice.user.models.UserModel;

public interface EmailProducer {

    void publishMessageEmail(UserModel userModel);

}