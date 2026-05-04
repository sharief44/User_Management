package com.sheik.User_Management.Security;

import java.nio.charset.StandardCharsets;
import java.security.Key;
import java.util.Date;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;


@Component
public class JwtUtil {
	
	
	@Value("${jwt.secret}")
	private String secret;
	
	@Value("${jwt.expiration}")
	private Long expiration;

    private Key getSignKey() {
        return Keys.hmacShaKeyFor(secret.getBytes(StandardCharsets.UTF_8));
    }

    public String generateToken(String email) {
        return Jwts.builder()
                .setSubject(email)
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis() + expiration))
                .signWith(getSignKey(), SignatureAlgorithm.HS256) 
                .compact();
    }
    
    public String extractEmail(String token) {
    	return extractAllClaims(token).getSubject();
    }
    
    private Claims extractAllClaims(String token) {

    	return Jwts.parserBuilder()
    			.setSigningKey(getSignKey())
    			.build()
    			.parseClaimsJws(token)
    			.getBody();
	}

	public boolean isTokenValid(String token, UserDetails userDetails) {
    	final String email = extractEmail(token);
    	return email.equals(userDetails.getUsername()) && ! isTokenExpired(token);
    }

	private boolean isTokenExpired(String token) {
		return extractAllClaims(token).getExpiration().before(new Date());
	}

	
	
	
//    public String extractEmail(String token) {
//        return Jwts.parserBuilder()   // ✅ new method
//                .setSigningKey(getSignKey())
//                .build()
//                .parseClaimsJws(token)
//                .getBody()
//                .getSubject();
//    }
	
	
	

}
