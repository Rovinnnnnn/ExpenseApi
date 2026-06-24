package com.expense.main;


import com.expense.main.UserModel.UserData;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.util.Date;

@Component
public class JwtUtil {
    private final String secret = "secret12345fortestingwdadwa333dsadwadwacvraea";
    private SecretKey getSigningKey() {
        return Keys.hmacShaKeyFor(secret.getBytes());
    }
    public String generateToken(String email) {
     return Jwts.builder().subject(email).issuedAt(new Date()).expiration(new Date(System.currentTimeMillis()+1000*60*60)).signWith(getSigningKey()).compact();

    }
    public String extractEmail(String Token) {
      Claims claims = Jwts.parser().verifyWith(getSigningKey()).build().parseSignedClaims(Token).getPayload();
      return claims.getSubject();
    }
}
