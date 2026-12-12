package com.vebmaster.webFluxWay.entity;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class UserResponse {
    int id;
    String name;
    String email;
    LocalDateTime created;
    LocalDateTime updated;

    public UserResponse(int id, String name, String email, LocalDateTime created, LocalDateTime updated) {
    }
}
