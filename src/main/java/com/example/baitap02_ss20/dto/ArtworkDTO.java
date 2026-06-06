package com.example.baitap02_ss20.dto;

import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
public class ArtworkDTO {

    private Long id;
    private String title;
    private String description;
    private Boolean isPublished;
    private String owner;
}