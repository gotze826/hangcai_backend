package com.hangcai.common.util;

import com.auth0.jwt.JWT;
import com.auth0.jwt.algorithms.Algorithm;
import com.auth0.jwt.interfaces.DecodedJWT;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.time.Instant;

@Component
public class JwtUtil {

    private final Algorithm algorithm;
    private final String issuer;
    private final long expireSeconds;

    public JwtUtil(
            @Value("${hangcai.jwt.secret}") String secret,
            @Value("${hangcai.jwt.issuer}") String issuer,
            @Value("${hangcai.jwt.expire-hours}") long expireHours) {
        this.algorithm = Algorithm.HMAC256(secret);
        this.issuer = issuer;
        this.expireSeconds = expireHours * 3600;
    }

    public String createToken(String userId, String role) {
        Instant now = Instant.now();
        return JWT.create()
                .withIssuer(issuer)
                .withSubject(userId)
                .withClaim("role", role)
                .withIssuedAt(now)
                .withExpiresAt(now.plusSeconds(expireSeconds))
                .sign(algorithm);
    }

    public TokenPayload parseToken(String token) {
        DecodedJWT jwt = JWT.require(algorithm).withIssuer(issuer).build().verify(token);
        return new TokenPayload(jwt.getSubject(), jwt.getClaim("role").asString());
    }

    public record TokenPayload(String userId, String role) {}
}
