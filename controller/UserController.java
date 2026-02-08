package com.user.interaction.user_interaction.controller;

import com.user.interaction.user_interaction.dto.User;
import com.user.interaction.user_interaction.producer.Producer;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("api/v1/users")
public class UserController {
    private Producer producer;

    public UserController(Producer producer) {
        this.producer = producer;
    }

    @PostMapping("/create")
    public ResponseEntity<String> createUser(@RequestBody User user) {
        producer.sendObject(user);
        return new ResponseEntity<>("User send to RabbitMQ...", HttpStatus.CREATED);
    }
}
