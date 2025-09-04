package com.platzi.pizza.web.config;

import com.auth0.jwt.JWT;
import com.auth0.jwt.algorithms.Algorithm;
import com.auth0.jwt.exceptions.JWTVerificationException;
import org.springframework.stereotype.Component;

import java.util.Date;
import java.util.concurrent.TimeUnit;

@Component
public class JwtUtil {

    private static final String SECRET = "pl4tz1_p1zz4";
    private static final Algorithm ALGORITHM = Algorithm.HMAC256(SECRET);

    public String createToken(String username) {
        return JWT.create().withSubject(username).withIssuer("platzi-pizzeria").withIssuedAt(new Date()).withExpiresAt(new Date(System.currentTimeMillis() + TimeUnit.DAYS.toMillis(15))).sign(ALGORITHM);
    }

    public boolean isValidToken(String token) {
        try {
            JWT.require(ALGORITHM).build().verify(token);
            return true;
        } catch (JWTVerificationException e) {
            return false;
        }

    }

    public String getUsernameFromToken(String token) {
        return JWT.require(ALGORITHM).build().verify(token).getSubject();
    }
}
