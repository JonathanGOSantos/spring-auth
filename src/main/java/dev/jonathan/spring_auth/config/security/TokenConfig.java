package dev.jonathan.spring_auth.config.security;

import java.time.Duration;
import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.Optional;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.convert.DurationUnit;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.stereotype.Component;

import com.auth0.jwt.JWT;
import com.auth0.jwt.algorithms.Algorithm;
import com.auth0.jwt.exceptions.JWTVerificationException;
import com.auth0.jwt.interfaces.DecodedJWT;

import dev.jonathan.spring_auth.domain.entity.UserEntity;

@Component
public class TokenConfig {
    @Value("${auth.token.secret}")
    private String secret;

    private static final String ISSUER = "BizuAprenderAPI";

    @Value("${auth.token.expirationTime}")
    @DurationUnit(ChronoUnit.MINUTES)
    public Duration tokenExpirationTime;

    @Value("${auth.token.refresh.expirationTime}")
    @DurationUnit(ChronoUnit.MINUTES)
    private Duration refreshTokenExpirationTime;

    public String generateToken(UserEntity user) {
        Algorithm algorithm = Algorithm.HMAC256(secret);
        return JWT.create()
                .withIssuer(ISSUER)
                .withClaim("userId", user.getId().toString())
                .withClaim("roles", user.getRoles().stream().map(GrantedAuthority::getAuthority).toList())
                .withSubject(user.getEmail())
                .withExpiresAt(Instant.now().plus(tokenExpirationTime))
                .withIssuedAt(Instant.now())
                .sign(algorithm);
    }

    public String generateRefreshToken(UserEntity user) {
        Algorithm algorithm = Algorithm.HMAC256(secret);
        return JWT.create()
                .withIssuer(ISSUER)
                .withSubject(user.getId().toString())
                .withExpiresAt(Instant.now().plus(refreshTokenExpirationTime))
                .withIssuedAt(Instant.now())
                .sign(algorithm);
    }

    public Optional<JwtUserData> validateToken(String token) {
        try {
            Algorithm algorithm = Algorithm.HMAC256(secret);

            DecodedJWT decode = JWT.require(algorithm)
                    .withIssuer(ISSUER)
                    .build().verify(token);

            return Optional.of(new JwtUserData(
                    UUID.fromString(decode.getClaim("userId").asString()),
                    decode.getSubject(),
                    decode.getClaim("roles").asList(String.class)
                )
            );
        } catch (JWTVerificationException ex) {
            return Optional.empty();
        }
    }

    public Boolean validateRefreshToken(String refreshToken) {
        if (refreshToken.isBlank()) return false;

        try {
            Algorithm algorithm = Algorithm.HMAC256(secret);

            JWT.require(algorithm)
                    .withIssuer(ISSUER)
                    .acceptExpiresAt(5)
                    .build()
                    .verify(refreshToken);

            return true;
        } catch (JWTVerificationException ex) {
            return false;
        }
    }

    public Duration getTokenExpirationTime() {
      return tokenExpirationTime;
    }

    public Duration getRefreshTokenExpirationTime() {
      return refreshTokenExpirationTime;
    }
}
