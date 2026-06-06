package com.example.baitap02_ss20.repository;

import com.example.baitap02_ss20.entity.Artwork;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ArtworkRepository extends JpaRepository<Artwork, Long> {
}