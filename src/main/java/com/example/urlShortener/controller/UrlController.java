package com.example.urlShortener.controller;

import com.example.urlShortener.service.UrlService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.Map;

@RestController
@RequiredArgsConstructor
@CrossOrigin
public class UrlController {

    private final UrlService service;

    @PostMapping("/api/shorten")
    public ResponseEntity<?> shorten(@RequestBody Map<String, String> request) {

        String originalUrl = request.get("url");

        // ❌ You were not validating null or empty input
        if (originalUrl == null || originalUrl.isBlank()) {
            return ResponseEntity.badRequest().body("URL is required");
        }

        String shortCode = service.shortenUrl(originalUrl);

        return ResponseEntity.ok(Map.of(
                "shortUrl", "http://localhost:8080/" + shortCode
        ));
    }

    @GetMapping("/{shortCode}")
    public ResponseEntity<?> redirect(@PathVariable String shortCode) {

        try {
            String originalUrl = service.getOriginalUrl(shortCode);

            return ResponseEntity
                    .status(302)
                    .location(URI.create(originalUrl))
                    .build();

        } catch (Exception e) {
            return ResponseEntity
                    .status(404)
                    .body("Short URL not found");
        }
    }
}
