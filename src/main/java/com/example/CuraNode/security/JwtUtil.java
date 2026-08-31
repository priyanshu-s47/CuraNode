package com.example.CuraNode.security;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jws;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import org.springframework.stereotype.Component;
import java.security.Key;
import java.util.Date;

@Component
public class JwtUtil {

    //validity of token in milisecond
    private static final long EXPIRATION_TIME = 36000000;
    //using standard HMAC-SHA algorithm to generate crptographic secure secret key
    private static final Key SECRET_KEY = Keys.secretKeyFor(SignatureAlgorithm.HS256);

    public String generateToken(String email){
        return Jwts.builder()
                .setSubject(email)// setting user's email
                .setIssuedAt(new Date(System.currentTimeMillis())) // today's date or time
                .setExpiration(new Date(System.currentTimeMillis()+ EXPIRATION_TIME)) //10 hours
                .signWith(SECRET_KEY) // set the generated SECRET_KEY as signature
                .compact(); //all things are combined and created a single string
    }

    public String extractEmail(String token){
        return Jwts.parserBuilder()
                .setSigningKey(SECRET_KEY) // opening the lock with our SECRET_KEY
                .build()
                .parseClaimsJws(token) // parsing(decoding) the token
                .getBody()
                .getSubject(); // extracting the email of user from subject
    }

    public boolean validateToken(String token , String email){
        // extracting email from token
        String extractedEmail =  extractEmail(token);
        // Checking if the expiry date inside the token is before the current time
        Date expiration = Jwts.parserBuilder()
                .setSigningKey(SECRET_KEY)
                .build()
                .parseClaimsJws(token)
                .getBody()
                .getExpiration();

         boolean isExpired = expiration.before(new Date());

         // if the email is matched and the token has not expired the return true (Valid)!
        return (extractedEmail.equals(email)&& !isExpired);

    }


}
