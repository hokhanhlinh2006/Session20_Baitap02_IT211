package com.example.baitap02_ss20.controller;

import com.example.baitap02_ss20.dto.ArtworkDTO;
import com.example.baitap02_ss20.service.ArtworkService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/gallery/artworks")
@RequiredArgsConstructor
public class ArtworkController {

    private final ArtworkService artworkService;

    @GetMapping
    public List<ArtworkDTO> getArtworks() {

        return artworkService.getArtworks();
    }
}