package com.example.baitap02_ss20.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "artworks")
@Getter
@Setter
public class Artwork {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;

    private String description;

    private Boolean isPublished;

    @ManyToOne
    @JoinColumn(name = "owner_id")
    private Account owner;
}