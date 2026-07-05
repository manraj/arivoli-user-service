package com.arivoliacademy.user.support;

import com.arivoliacademy.maan.security.jwt.JwtClaimsExtractor;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.time.Instant;
import java.util.Date;
import java.util.List;
import java.util.Set;
import java.util.UUID;

public final class UserTestJwtSupport {

    private static final String TEST_SECRET = "test-secret-key-must-be-at-least-256-bits-long-for-hmac-sha256";
    private static final String ISSUER = "arivoli-academy";

    private UserTestJwtSupport() {
    }

    public static String userToken(String authUserId) {
        return token(authUserId, Set.of("USER"), Set.of(
                "USER_PROFILE_VIEW",
                "USER_PROFILE_CREATE",
                "USER_PROFILE_UPDATE"
        ));
    }

    public static String adminToken(String authUserId) {
        return token(authUserId, Set.of("SUPER_ADMIN"), Set.of(
                "USER_PROFILE_VIEW",
                "USER_PROFILE_CREATE",
                "USER_PROFILE_UPDATE",
                "USER_PROFILE_ADMIN_VIEW",
                "USER_PROFILE_ADMIN_UPDATE"
        ));
    }

    public static String tokenWithoutPermissions(String authUserId) {
        return token(authUserId, Set.of("USER"), Set.of());
    }

    private static String token(String authUserId, Set<String> roles, Set<String> permissions) {
        Instant now = Instant.now();
        return Jwts.builder()
                .issuer(ISSUER)
                .subject(authUserId)
                .claim(JwtClaimsExtractor.CLAIM_USERNAME, "user-" + authUserId.substring(0, 8))
                .claim(JwtClaimsExtractor.CLAIM_EMAIL, authUserId + "@example.com")
                .claim(JwtClaimsExtractor.CLAIM_DISPLAY_NAME, "Test User")
                .claim(JwtClaimsExtractor.CLAIM_ROLES, List.copyOf(roles))
                .claim(JwtClaimsExtractor.CLAIM_PERMISSIONS, List.copyOf(permissions))
                .issuedAt(Date.from(now))
                .expiration(Date.from(now.plusSeconds(3600)))
                .signWith(signingKey())
                .compact();
    }

    public static String randomAuthUserId() {
        return UUID.randomUUID().toString();
    }

    private static SecretKey signingKey() {
        return Keys.hmacShaKeyFor(TEST_SECRET.getBytes(StandardCharsets.UTF_8));
    }
}
