package com.microservice.user.configs;

import org.springframework.amqp.core.Queue;
import org.springframework.amqp.support.converter.JacksonJsonMessageConverter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import org.springframework.beans.factory.annotation.Value;
import tools.jackson.databind.json.JsonMapper;

@Configuration // tells spring to use this as a factory of beans
public class RabbitMQConfig {
    @Bean
    public JacksonJsonMessageConverter messageConverter() {
        JsonMapper objectMapper = new JsonMapper();

        return new JacksonJsonMessageConverter(objectMapper, "com.microservice.user.*");
    }


    // create this queue on start
    @Bean
    public Queue emailQueue(@Value("${broker.queue.email.name}") String queueName) {
        return new Queue(queueName, true);
    }
    
}
