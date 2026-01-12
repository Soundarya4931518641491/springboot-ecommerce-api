package com.example.demo.security;

import java.util.Date;
import javax.crypto.SecretKey;

import org.springframework.stereotype.Component;

import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;

@Component
public class JwtUtil {
	private static final SecretKey secretKey = Keys.secretKeyFor(SignatureAlgorithm.HS256);
	private final long validityInMilliseconds = 3600000;
	public String generateToken(String mobile) {
		Date now = new Date(System.currentTimeMillis());
		Date expiryDate = new Date(now.getTime() + validityInMilliseconds);
		return Jwts.builder().setSubject(mobile).setIssuedAt(now).setExpiration(expiryDate).signWith(secretKey)
				.compact();
	}

	public String getEmail(String token) {
		return Jwts.parser().setSigningKey(secretKey).parseClaimsJws(token).getBody().getSubject();
	}

	public boolean validateToken(String token) {
		try {
			Jwts.parser().setSigningKey(secretKey).parseClaimsJws(token);
			return true;
		} catch (JwtException | IllegalArgumentException e) {
			throw new RuntimeException("Invalid JWT token");
		}
	}
}