package com.ob.bachatgat.auth;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

import javax.crypto.SecretKey;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import io.jsonwebtoken.Claims;
import java.util.Date;
import java.util.function.Function;


@Service
public class JwtService {

        private final  SecretKey signingKey;

        public JwtService(
                @Value("${security.jwt.secret}") String secret) {

            byte[] keyBytes = Decoders.BASE64.decode(secret);

            this.signingKey = Keys.hmacShaKeyFor(keyBytes);
        }

        public String generateToken(UserDetails userDetails) {
            Date now=new Date();
            Date expiration=new Date(now.getTime()+ 15 * 60 * 1000L);

            return Jwts.builder()
                    .subject(userDetails.getUsername())
                    .issuedAt(now)
                    .expiration(expiration)
                    .signWith(signingKey, SignatureAlgorithm.HS256)
                    .compact();

        }
    public String extractUsername(String token) {
        return extractClaim(token, Claims::getSubject);
    }

    public boolean isTokenValid(String token, UserDetails userDetails) {
         String username = extractUsername(token);
         return (username.equals(userDetails.getUsername())&&!isTokenExpired(token));
    }

    private boolean isTokenExpired(String token) {
        return extractClaim(token, Claims::getExpiration)
                .before(new Date());
    }

    private <T> T extractClaim(
            String token,
            Function<Claims, T> resolver) {

        Claims claims = Jwts.parser()
                .verifyWith(signingKey)
                .build()
                .parseSignedClaims(token)
                .getPayload();

        return resolver.apply(claims);
    }
}
