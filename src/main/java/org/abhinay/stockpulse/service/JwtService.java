package org.abhinay.stockpulse.service;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.util.Date;

@Service
public class JwtService {

    private final SecretKey key;

    public JwtService(@Value("${jwt.secret}") String secret)
    {
        this.key = Keys.hmacShaKeyFor(secret.getBytes(StandardCharsets.UTF_8));
    }

    public String generateToken(String username)
    {
        long oneHour = 1000 * 60 * 60;
        return Jwts.builder()
                .setSubject(username)
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis() + oneHour))
                .signWith(key, SignatureAlgorithm.HS256)
                .compact();
    }

    private Claims extractAllClaims(String token) //Issued at, expiry, subject and all are the things which known after opening the token and that is under it.
    {
        return Jwts.parserBuilder().setSigningKey(key).build().parseClaimsJws(token).getBody();
    }

    public String extractUsername(String token) {
        Claims name = extractAllClaims(token);
        String subject = name.getSubject();
        return subject;
    }

    public boolean isTokenValid(String token, String username)
    {
        try
        {
            Claims claims = extractAllClaims(token);
            boolean sameUser = claims.getSubject().equals(username);
            boolean notExpired = claims.getExpiration().after(new Date());
            return sameUser && notExpired;
        }
        catch(JwtException e)
        {
            return false;
        }
    }
}
