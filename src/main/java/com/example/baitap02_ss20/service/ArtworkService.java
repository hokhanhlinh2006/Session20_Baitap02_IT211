package com.example.baitap02_ss20.service;

import com.example.baitap02_ss20.dto.ArtworkDTO;
import com.example.baitap02_ss20.entity.Artwork;
import com.example.baitap02_ss20.repository.ArtworkRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ArtworkService {

    private final ArtworkRepository artworkRepository;

    public List<ArtworkDTO> getArtworks() {

        Authentication authentication =
                SecurityContextHolder
                        .getContext()
                        .getAuthentication();

        String username =
                authentication.getName();

        Set<String> roles =
                authentication.getAuthorities()

                        .stream()

                        .map(
                                GrantedAuthority::getAuthority
                        )

                        .collect(Collectors.toSet());

        List<Artwork> artworks =
                artworkRepository.findAll();

        if (roles.contains("ROLE_ADMIN")) {

            return artworks

                    .stream()

                    .map(this::toDTO)

                    .toList();
        }

        return artworks

                .stream()

                .filter(artwork ->

                        artwork.getIsPublished()

                                ||

                                artwork.getOwner()
                                        .getUsername()
                                        .equals(username)
                )

                .map(this::toDTO)

                .toList();
    }

    private ArtworkDTO toDTO(
            Artwork artwork
    ) {

        return ArtworkDTO.builder()
                .id(artwork.getId())
                .title(artwork.getTitle())
                .description(artwork.getDescription())
                .isPublished(
                        artwork.getIsPublished()
                )
                .owner(
                        artwork.getOwner()
                                .getUsername()
                )
                .build();
    }
}