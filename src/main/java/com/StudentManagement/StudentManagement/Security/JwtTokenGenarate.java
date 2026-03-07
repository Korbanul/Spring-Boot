package com.StudentManagement.StudentManagement.Security;

import com.StudentManagement.StudentManagement.Entity.Users;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.ExpiredJwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.MalformedJwtException;
import io.jsonwebtoken.security.Keys;
import io.jsonwebtoken.security.SignatureException;
import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;

import java.util.Date;

@Component
//@AllArgsConstructor
@RequiredArgsConstructor
public class JwtTokenGenarate {


    @Value("${jwt.secrectkey}")
    private String secrectkey;



    private SecretKey getSecrectKey(){
        return Keys.hmacShaKeyFor(secrectkey.getBytes(StandardCharsets.UTF_8));
    }


    public String GenerateJwtToken(Users user){
        return Jwts.builder()
                .subject(user.getUsername())
                .claim("userId",user.getId().toString())
                .issuedAt(new Date())
                .expiration(new Date(System.currentTimeMillis()+1000*60*20))
                .signWith(getSecrectKey())
                .compact();
    }

    public String getUsernameFromToken(String token) {
        try {
            Claims claims = Jwts.parser()
                    .verifyWith(getSecrectKey())
                    .build()
                    .parseSignedClaims(token)
                    .getPayload();
            return claims.getSubject();
        } catch (ExpiredJwtException e) {
            throw new IllegalArgumentException("Token has expired");
        } catch (MalformedJwtException e) {
            throw new IllegalArgumentException("Invalid token format");
        } catch (SignatureException e) {
            throw new IllegalArgumentException("Token signature mismatch");
        } catch (Exception e) {
            throw new IllegalArgumentException("Authentication failed");
        }
    }



}
