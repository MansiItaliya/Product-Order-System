package com.example.Security;

import java.nio.charset.StandardCharsets;
import java.security.Key;
import java.util.Date;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Component;

import com.example.Utils.ErrorMessages;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.ExpiredJwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.MalformedJwtException;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.UnsupportedJwtException;
import io.jsonwebtoken.security.Keys;
@Component
public class JwtTokenProvider {
	
	@Value("${app.jwtSecret}")
	private String jwtSecret;
	
	@Value("${app.jwtExpirationInMs}")
	private int jwtExpirtionInMs;
	
	private static final Logger LOGGER=LoggerFactory.getLogger(JwtTokenProvider.class);
	
	public String generateJwtToken(Authentication authentication) {
		Date now = new Date();
		Date exp = new Date(System.currentTimeMillis()+jwtExpirtionInMs);
		UserPrincipal userPrincipal = (UserPrincipal) authentication.getPrincipal();
		return Jwts.builder().setSubject(String.valueOf(userPrincipal.getId()))
		.setIssuedAt(now)
		.setExpiration(exp)
		.signWith(getSecretKey(),SignatureAlgorithm.HS256)
		.compact();		
	}
	
	public int getUserIdFromJWT(String token) {
		Claims claims= Jwts.parserBuilder()
				.setSigningKey(getSecretKey())
				.build()
				.parseClaimsJws(token)
				.getBody();
		return Integer.parseInt(claims.getSubject());
	}
	
	public boolean validateJwtToken(String jwtToken) {
		try {
			Jwts.parserBuilder().setSigningKey(getSecretKey()).build().parseClaimsJws(jwtToken);
			return true;
		}catch (MalformedJwtException ex) {
			LOGGER.error(ErrorMessages.JWT_MALFORMED);
		}catch (UnsupportedJwtException e) {
			LOGGER.error(ErrorMessages.JWT_UNSUPPORTED);
		}catch (ExpiredJwtException e) {
			LOGGER.error(ErrorMessages.JWT_EXPIRED);
		}catch (IllegalArgumentException e) {
			LOGGER.error(ErrorMessages.JWT_EMPTY_OR_NULL);
		}
		
	return false;	
	}
	
	public Key getSecretKey() {
		return Keys.hmacShaKeyFor(jwtSecret.getBytes(StandardCharsets.UTF_8));
	}


}
