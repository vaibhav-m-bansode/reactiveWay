package com.vebmaster.webFluxWay.entity;

import lombok.Builder;
import lombok.Value;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;

import java.time.LocalDateTime;

@Builder
@Value

public class User {

    int id;
    String name;
    String email;
    @CreatedDate
    LocalDateTime created;
    @LastModifiedDate
    LocalDateTime updated;

    public static UserResponse toUserResponse(User user) {
        return new UserResponse(user.id,user.name,user.email,user.created,user.updated);
    };
    public static User fromUserResponse(UserResponse a) {
        return new User(a.getId(),a.getName(),a.getEmail(),a.getCreated(),a.getUpdated());
    }
}
