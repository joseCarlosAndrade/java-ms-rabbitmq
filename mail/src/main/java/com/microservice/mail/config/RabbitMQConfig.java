package com.microservice.mail.config;

import org.springframework.amqp.core.Queue;
import org.springframework.amqp.support.converter.JacksonJsonMessageConverter;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import tools.jackson.databind.json.JsonMapper;

@Configuration
public class RabbitMQConfig {
    @Value("${broker.queue.email.name}")
    private String queueName;     

    @Bean
    public Queue queue(){
        return new Queue(queueName, true);
    }

    public JacksonJsonMessageConverter messageConverter() {
        JsonMapper jsonMapper = new JsonMapper();

        return new JacksonJsonMessageConverter(jsonMapper, "com.microservice.user.*", "com.microservice.mail.*");
    }
}
