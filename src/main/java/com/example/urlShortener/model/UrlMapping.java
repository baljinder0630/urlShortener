package com.example.urlShortener.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UrlMapping {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    // ❌ Id should start with lowercase (Java convention)

    @Column(unique = true)
    private String shortCode;

    @Column(length = 2048)
    private String originalURL;

    private Long clickCount = 0L;
}
