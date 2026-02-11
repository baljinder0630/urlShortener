package com.example.urlShortener.service;

import com.example.urlShortener.model.UrlMapping;
import com.example.urlShortener.repository.UrlMappingRepository;
import com.example.urlShortener.utils.Base62Encoder;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UrlService {

    private final UrlMappingRepository repository;

    public String shortenUrl(String originalUrl) {

        if (!originalUrl.startsWith("http://") && !originalUrl.startsWith("https://")) {
            originalUrl = "https://" + originalUrl;
        }

        UrlMapping url = UrlMapping.builder()
                .originalURL(originalUrl)
                .clickCount(0L) // ❌ ensure explicitly set (builder ignores default field value sometimes)
                .build();

        url = repository.save(url);

        String shortCode = Base62Encoder.encode(url.getId());
        url.setShortCode(shortCode);

        repository.save(url);

        return shortCode;
    }

    public String getOriginalUrl(String shortCode) {

        UrlMapping url = repository.findByShortCode(shortCode)
                .orElseThrow(() -> new RuntimeException("URL not found"));

        url.setClickCount(url.getClickCount() + 1);
        repository.save(url);

        return url.getOriginalURL();
    }
}
