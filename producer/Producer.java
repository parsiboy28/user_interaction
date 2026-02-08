package com.user.interaction.user_interaction.producer;

import com.user.interaction.user_interaction.dto.User;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
public class Producer {
    private static final Logger LOGGER = LoggerFactory.getLogger(Producer.class);

    @Value("${rabbitmq.exchange.name}")
    private String exchangeName;
    @Value("get.user.object")
    private String routingKey;
    private RabbitTemplate rabbitTemplate;

    //injects the rabbitTemplate dependency
    public Producer(RabbitTemplate rabbitTemplate) {
        this.rabbitTemplate = rabbitTemplate;
    }

    public void sendObject(User user) {
        LOGGER.info(String.format("Object sent -> %s", user.toString()));
        rabbitTemplate.convertAndSend(exchangeName, routingKey,user);
    }
}
