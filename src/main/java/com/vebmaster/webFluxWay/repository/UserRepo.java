package com.vebmaster.webFluxWay.repository;

import com.vebmaster.webFluxWay.entity.User;
import org.springframework.data.r2dbc.repository.R2dbcRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepo extends R2dbcRepository<User, Integer> {
}
