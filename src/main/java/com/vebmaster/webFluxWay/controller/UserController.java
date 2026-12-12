package com.vebmaster.webFluxWay.controller;

import com.vebmaster.webFluxWay.entity.User;
import com.vebmaster.webFluxWay.entity.UserResponse;
import com.vebmaster.webFluxWay.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.time.Duration;

@RestController
@RequestMapping("/api/v1/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    @GetMapping("/{id}")
    public Mono<UserResponse> getUser(@PathVariable int id) {
       return  userService.getUser(id)
               .map( m -> m.toUserResponse(m));
    }

    @GetMapping("/")
    public Flux<UserResponse> getAll() {
        return userService.getAllUser()
                .delayElements(Duration.ofMillis(1000));
    }

    @PostMapping
    public Mono<ResponseEntity<UserResponse>> createUser(@RequestBody Mono<UserResponse> user) {
        return user
                .flatMap(userService::createUser)
                .map(ResponseEntity::ok);
    }
}
