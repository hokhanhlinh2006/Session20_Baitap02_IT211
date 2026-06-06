package com.example.baitap02_ss20.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "token_sessions")
@Getter
@Setter
public class TokenSession {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String refreshTokenValue;

    private Boolean isRevoked;

    private Boolean isExpired;

    @ManyToOne
    @JoinColumn(name = "account_id")
    private Account account;
}