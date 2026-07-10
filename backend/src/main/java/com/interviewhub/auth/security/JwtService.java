package com.interviewhub.auth.security;

import com.interviewhub.auth.entity.User;
import com.interviewhub.config.JwtProperties;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;

import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.stereotype.Service;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.util.Date;
import java.util.*;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class JwtService {

    private final JwtProperties jwtProperties;

    private SecretKey getSigningKey() {

        return Keys.hmacShaKeyFor(
                jwtProperties.getSecret()
                        .getBytes(StandardCharsets.UTF_8));

    }

    public String generateAccessToken(UserPrincipal principal) {

        Map<String, Object> claims = new HashMap<>();

        claims.put("uid", principal.getUserId());

        claims.put(
                "roles",
                principal.getAuthorities()
                        .stream()
                        .map(GrantedAuthority::getAuthority)
                        .collect(Collectors.toList()));

        Date now = new Date();

        Date expiry = new Date(
                now.getTime()
                        + jwtProperties.getAccessTokenExpiration());

        return Jwts.builder()

                .claims(claims)

                .subject(principal.getUsername())

                .issuedAt(now)

                .expiration(expiry)

                .id(UUID.randomUUID().toString())

                .signWith(getSigningKey())

                .compact();

    }

    public String generateRefreshToken(UserPrincipal principal) {

        Date now = new Date();

        Date expiry = new Date(
                now.getTime()
                        + jwtProperties.getRefreshTokenExpiration());

        return Jwts.builder()

                .subject(principal.getUsername())

                .issuedAt(now)

                .expiration(expiry)

                .id(UUID.randomUUID().toString())

                .signWith(getSigningKey())

                .compact();

    }

    public String extractUsername(String token) {

        return extractClaims(token).getSubject();

    }

    public UUID extractUserId(String token) {

        return UUID.fromString(
                extractClaims(token)
                        .get("uid")
                        .toString());

    }

    public boolean isTokenValid(String token, UserPrincipal principal) {

        String username = extractUsername(token);

        return username.equals(principal.getUsername())
                && !isTokenExpired(token);

    }

    private boolean isTokenExpired(String token) {

        return extractClaims(token)
                .getExpiration()
                .before(new Date());

    }

    private Claims extractClaims(String token) {

        return Jwts.parser()

                .verifyWith(getSigningKey())

                .build()

                .parseSignedClaims(token)

                .getPayload();

    }

}

