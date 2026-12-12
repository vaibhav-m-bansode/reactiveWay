package com.vebmaster.webFluxWay.service;

import com.vebmaster.webFluxWay.entity.User;
import com.vebmaster.webFluxWay.entity.UserResponse;
import com.vebmaster.webFluxWay.repository.UserRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.dao.DuplicateKeyException;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepo userRepo;


    public Mono<UserResponse> getUser(int id) {
        return userRepo.findById(id)
                .switchIfEmpty(Mono.error( new ResponseStatusException(HttpStatus.NOT_FOUND,"User Not Found")))
                .map(User::toUserResponse);
    }

    public Flux<UserResponse> getAllUser() {
        return userRepo.findAll()
                .map(User::toUserResponse);
    }

    public Mono<UserResponse> createUser(UserResponse a) {
        User user = User.fromUserResponse(a);
        user.setId(null);
        return userRepo.save(user)
                .map(User::toUserResponse)
                .onErrorResume(DuplicateKeyException.class,
                        ex -> Mono.error(
                                new ResponseStatusException(HttpStatus.CONFLICT,"User Already Exists")
                        ));
    }
}
