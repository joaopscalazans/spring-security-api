package com.joaopscalazans.security_user_api.security;

import com.auth0.jwt.JWT;
import com.auth0.jwt.algorithms.Algorithm;
import com.auth0.jwt.exceptions.JWTCreationException;
import com.auth0.jwt.exceptions.JWTVerificationException;
import com.joaopscalazans.security_user_api.exception.BusinessException;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.time.temporal.ChronoUnit;

@Service
public class TokenService {

    private final String TOKEN_SECRET;
    private final String ISSUER = "security_user_api";

    public TokenService(@Value("${dev.key.jwt}") String tokenSecret) {
        this.TOKEN_SECRET = tokenSecret;
    }

    public String generateToken(String username) {
        try {
            Algorithm algorithm = Algorithm.HMAC256(TOKEN_SECRET);
            return JWT
                    .create()
                    .withIssuer(ISSUER)
                    .withExpiresAt(expiresAt())
                    .withSubject(username)
                    .sign(algorithm);
        }catch (JWTCreationException e) {
            throw new BusinessException("Error creating token");
        }
    }

    private Instant expiresAt() {
        return Instant.now().plus(4, ChronoUnit.HOURS);
    }

    public String validateToken(String token) {
        try{
            Algorithm algorithm = Algorithm.HMAC256(TOKEN_SECRET);
            return  JWT.require(algorithm)
                    .withIssuer(ISSUER)
                    .build()
                    .verify(token)
                    .getSubject();
        }catch (JWTVerificationException e) {
            return null;
        }
    }
}
