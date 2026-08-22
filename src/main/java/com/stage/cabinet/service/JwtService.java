package com.stage.cabinet.service;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;

import org.springframework.stereotype.Service;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.util.Date;

@Service
public class JwtService {

    private final SecretKey key =
            Keys.hmacShaKeyFor(
                    "ma-cle-secrete-tres-longue-pour-docsmart-2026-123456"
                            .getBytes(StandardCharsets.UTF_8)
            );


    public String generateToken(
            Long id,
            String email,
            String role) {

        return Jwts.builder()

                .subject(email)

                .claim("id", id)

                .claim("role", role)

                .issuedAt(new Date())

                .expiration(
                        new Date(
                                System.currentTimeMillis()
                                        + 1000L * 60 * 60 * 8
                        )
                )

                .signWith(key)

                .compact();
    }


    public Claims extractAllClaims(
            String token) {

        return Jwts.parser()

                .verifyWith(key)

                .build()

                .parseSignedClaims(token)

                .getPayload();
    }


    public String extractEmail(
            String token) {

        return extractAllClaims(token)
                .getSubject();
    }


    public String extractRole(
            String token) {

        return extractAllClaims(token)
                .get("role", String.class);
    }


    public Long extractId(
            String token) {

        return extractAllClaims(token)
                .get("id", Long.class);
    }


    public boolean isTokenValid(
            String token) {

        try {

            extractAllClaims(token);

            return true;

        } catch (Exception e) {

            return false;
        }
    }
}