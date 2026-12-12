package com.vebmaster.webFluxWay.service;

import com.vebmaster.webFluxWay.entity.User;
import com.vebmaster.webFluxWay.entity.UserResponse;
import com.vebmaster.webFluxWay.repository.UserRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepo userRepo;


    public Mono<User> getUser(int id) {
        return userRepo.findById(id)
                .switchIfEmpty(Mono.defer(() -> Mono.error(new Exception("User not found!"))));
    }

    public Flux<UserResponse> getAllUser() {
        return userRepo.findAll()
                .map(User::toUserResponse);
    }

    public Mono<UserResponse> createUser(UserResponse a) {

        return userRepo.save(User.fromUserResponse(a))
                .map(User::toUserResponse);
    }
}
