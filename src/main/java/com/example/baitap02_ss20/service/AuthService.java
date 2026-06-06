package com.example.baitap02_ss20.service;

import com.example.baitap02_ss20.config.JwtService;
import com.example.baitap02_ss20.dto.AuthResponse;
import com.example.baitap02_ss20.dto.LoginRequest;
import com.example.baitap02_ss20.dto.RefreshRequest;
import com.example.baitap02_ss20.entity.Account;
import com.example.baitap02_ss20.entity.TokenSession;
import com.example.baitap02_ss20.repository.AccountRepository;
import com.example.baitap02_ss20.repository.TokenSessionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final AuthenticationManager authenticationManager;

    private final AccountRepository accountRepository;

    private final TokenSessionRepository tokenSessionRepository;

    private final JwtService jwtService;

    public AuthResponse login(
            LoginRequest request
    ) {

        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        request.getUsername(),
                        request.getPassword()
                )
        );

        Account account =
                accountRepository
                        .findByUsername(request.getUsername())
                        .orElseThrow();

        String accessToken =
                jwtService.generateAccessToken(account);

        String refreshToken =
                jwtService.generateRefreshToken(account);

        TokenSession tokenSession =
                new TokenSession();

        tokenSession.setRefreshTokenValue(refreshToken);
        tokenSession.setIsExpired(false);
        tokenSession.setIsRevoked(false);
        tokenSession.setAccount(account);

        tokenSessionRepository.save(tokenSession);

        return new AuthResponse(
                accessToken,
                refreshToken
        );
    }

    public AuthResponse refresh(
            RefreshRequest request
    ) {

        TokenSession tokenSession =
                tokenSessionRepository
                        .findByRefreshTokenValue(
                                request.getRefreshToken()
                        )
                        .orElseThrow();

        if (tokenSession.getIsRevoked()
                || tokenSession.getIsExpired()) {

            throw new RuntimeException(
                    "Refresh token invalid"
            );
        }

        String accessToken =
                jwtService.generateAccessToken(
                        tokenSession.getAccount()
                );

        return new AuthResponse(
                accessToken,
                request.getRefreshToken()
        );
    }

    public void logout(String username) {

        Account account =
                accountRepository
                        .findByUsername(username)
                        .orElseThrow();

        tokenSessionRepository.findAll()

                .stream()

                .filter(token ->
                        token.getAccount()
                                .getId()
                                .equals(account.getId()))

                .forEach(token -> {
                    token.setIsRevoked(true);
                    tokenSessionRepository.save(token);
                });
    }
}