package com.ob.bachatgat.auth;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import javax.crypto.SecretKey;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;


@Service
public class JwtService {

        private final  SecretKey signingKey;

        public JwtService(
                @Value("${security.jwt.secret}") String secret) {

            byte[] keyBytes = Decoders.BASE64.decode(secret);

            this.signingKey = Keys.hmacShaKeyFor(keyBytes);
        }
}
