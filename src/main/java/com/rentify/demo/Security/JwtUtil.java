package com.rentify.demo.Security;


import com.rentify.demo.Entity.Role;
import com.rentify.demo.Entity.User;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import org.hibernate.type.TrueFalseConverter;
import org.springframework.stereotype.Component;

import java.security.Key;
import java.util.Date;
import java.util.List;


@Component
public class JwtUtil {


    private final String SECRET= "MY-SUPER-SECRET-KEY-MY-SUPER-SECRET-KEY";

    private Key getKey(){
        return Keys.hmacShaKeyFor(SECRET.getBytes());
    }

    private final long jwtExpirationMs= 1000*60*60*6;

    public String generateToken(String userName, List<String> roles){
        return Jwts.builder()
                .setSubject(userName)
                .claim("roles",roles)
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis()+jwtExpirationMs))
                .signWith(getKey())
                .compact();
    }

    public String extractUserName(String token){
        return getClaims(token).getSubject();
    }

    public List<String> extractRoles(String token){
        return getClaims(token).get("roles",List.class);
    }
    
    public boolean validateToken(String token){
        try{
            getClaims(token);
            return true;
        }
        catch (Exception e){
            return false;
        }
    }

    private Claims getClaims(String token) {
        return Jwts.parserBuilder()
                .setSigningKey(getKey())
                .build()
                .parseClaimsJws(token)
                .getBody();
    }


}
