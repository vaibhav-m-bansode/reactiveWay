package com.vebmaster.webFluxWay.entity;

import lombok.*;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.Id;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.relational.core.mapping.Table;

import java.time.LocalDateTime;


@Data
@Table("users")
@NoArgsConstructor
public class User {

    @Id
    Integer id;

    String name;
    String email;

    @CreatedDate
    LocalDateTime created;

    @LastModifiedDate
    LocalDateTime updated;

    public static UserResponse toUserResponse(User user) {
        return new UserResponse(user.id,user.name,user.email,user.created,user.updated);
    }
    public static User fromUserResponse(UserResponse a) {
        User user = new User();
        user.id = a.getId();
        user.name = a.getName();
        user.email = a.getEmail();

        return user;
    }
}
