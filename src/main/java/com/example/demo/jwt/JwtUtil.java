package com.example.demo.jwt;


import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import org.springframework.stereotype.Component;


import javax.crypto.SecretKey;
import java.util.Date;
@Component
public class JwtUtil
{
    private final String secretKey="e3ff5f077839c1331b1d893a728246685cb7dba9e3a77bffe7d52eaccf660988";

    private SecretKey getSecretKey() {
        byte[] keyBytes = Decoders.BASE64.decode(secretKey);
        return Keys.hmacShaKeyFor(keyBytes);
    }

    public String generateToken(String username)
    {
 return Jwts.builder()
         .subject(username)
         .issuedAt(new Date())
         .expiration(new Date(System.currentTimeMillis()*15*60*1000))
         .signWith(getSecretKey())
         .compact();
    }
    public String extractUsername(String token)
    {
        return Jwts.parser()
                .verifyWith(getSecretKey())
                .build()
                .parseSignedClaims(token)
                .getPayload()
                .getSubject();
    }
}
