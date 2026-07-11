package com.microservice.user.producer.rabbitmq;

import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import com.microservice.user.dtos.EmailRecordDto;
import com.microservice.user.models.UserModel;
import com.microservice.user.producer.EmailProducer;

@Component // tells spring to use this concrete implementation
public class EmailProducerRabbitMQ implements EmailProducer {
    final RabbitTemplate rabbitTemplate;

    @Value(value = "${broker.queue.email.name}")
    private String routingKey;

    public EmailProducerRabbitMQ(RabbitTemplate rabbitTemplate) {
        this.rabbitTemplate = rabbitTemplate;
    }



    @Override
    public void publishMessageEmail(UserModel userModel) {
        EmailRecordDto emailDto = EmailRecordDto.builder()
            .userId(userModel.getId())
            .emailTo(userModel.getEmail())
            .subject("Cadastro Realizado com Sucesso")
            .text("Seja bem vindo **" + userModel.getName() + "** !\nAproveite a plataforma!" )
            .build();
        
        rabbitTemplate.convertAndSend("", routingKey, emailDto);
    }
}
