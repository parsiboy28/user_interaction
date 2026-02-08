package com.user.interaction.user_interaction.consumer;

import com.user.interaction.user_interaction.dto.User;
import com.user.interaction.user_interaction.producer.Producer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Service;

@Service
public class Consumer {
    private static final Logger LOGGER = LoggerFactory.getLogger(Consumer.class);

    @RabbitListener(queues = {"user.queue"})
    public void consumeMessage(User user) {
        LOGGER.info(String.format("Object received -> %s", user));
    }
}
