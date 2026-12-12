package com.vebmaster.webFluxWay.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class UserResponse {
    int id;
    String name;
    String email;
    LocalDateTime created;
    LocalDateTime updated;


}
