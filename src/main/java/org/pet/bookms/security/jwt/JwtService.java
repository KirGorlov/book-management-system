package org.pet.bookms.security.jwt;

import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import lombok.AllArgsConstructor;
import org.pet.bookms.database.entity.User;
import org.pet.bookms.security.UserDetailsImpl;
import org.springframework.stereotype.Component;

import java.nio.charset.StandardCharsets;
import java.security.Key;
import java.util.Date;
import java.util.Objects;

@Component
@AllArgsConstructor
public class JwtService {

    private final JwtProperties properties;

    private Key getSignKey() {
        return Keys.hmacShaKeyFor(
                properties
                        .getSecret()
                        .getBytes(StandardCharsets.UTF_8)
        );
    }

    public String generateToken(User user) {
        return Jwts.builder()
                .subject(user.getId().toString())
                .claim("email", user.getEmail())
                .claim("role", user.getRole().name())
                .issuedAt(new Date())
                .expiration(new Date(
                        System.currentTimeMillis() +
                        properties.getExpirationMs()))
                .signWith(getSignKey())
                .compact();
    }

    public String extractEmail(String token) {
        return Jwts.parser()
                .setSigningKey(getSignKey())
                .build()
                .parseSignedClaims(token)
                .getPayload()
                .getSubject();
    }

    public Long extractUserId(String token) {
        return Long.parseLong(
                Jwts.parser()
                        .setSigningKey(getSignKey())
                        .build()
                        .parseSignedClaims(token)
                        .getPayload()
                        .getSubject()
        );
    }

    public boolean isTokenValid(String token) {
        try {
            Jwts.parser()
                    .setSigningKey(getSignKey())
                    .build()
                    .parseSignedClaims(token);
            return true;
        } catch (JwtException e) {
            return false;
        }
    }

    public boolean isTokenValid(String token, UserDetailsImpl userDetails) {
        try {
            Long userId = extractUserId(token);
            return Objects.equals(userId, userDetails.getId()) && isTokenValid(token);
        } catch (JwtException e) {
            return false;
        }
    }

}
