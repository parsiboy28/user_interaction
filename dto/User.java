package com.user.interaction.user_interaction.dto;

import lombok.Data;

//adding the @Data so that spring automatically sets up the getters, setters, toString
@Data
public class User {
    private String username;
    private String email;
    private String password;
}
