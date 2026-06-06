package com.example.baitap02_ss20.repository;

import com.example.baitap02_ss20.entity.TokenSession;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface TokenSessionRepository
        extends JpaRepository<TokenSession, Long> {

    Optional<TokenSession> findByRefreshTokenValue(
            String refreshTokenValue
    );

}