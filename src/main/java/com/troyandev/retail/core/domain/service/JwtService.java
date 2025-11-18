package com.troyandev.retail.core.domain.service;

import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.JwtParser;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;

import com.troyandev.retail.core.domain.composite.JwtComposite;

import javax.crypto.SecretKey;

@Service
public class JwtService {

  private final long jwtExpiration;

  private final SecretKey signInKey;

  private final JwtParser jwtParser;

  JwtService(
      @Value("${security.jwt.secret-key}") String secretKey,
      @Value("${security.jwt.expiration-time}") long jwtExpiration) {
    this.jwtExpiration = jwtExpiration;
    this.signInKey = Keys.hmacShaKeyFor(secretKey.getBytes());
    this.jwtParser = Jwts.parser().verifyWith(signInKey).build();
  }

  public String extractUsername(String token) {
    return extractClaim(token, Claims::getSubject);
  }

  public <T> T extractClaim(String token, Function<Claims, T> claimsResolver) {
    final Claims claims = extractAllClaims(token);
    return claimsResolver.apply(claims);
  }

  public JwtComposite generateToken(UserDetails userDetails) {

    long expiredAt = System.currentTimeMillis() + jwtExpiration;

    String token = buildToken(new HashMap<>(), userDetails, new Date(expiredAt));

    return new JwtComposite(token, jwtExpiration, expiredAt);
  }

  private String buildToken(
      Map<String, Object> extraClaims, UserDetails userDetails, Date expiration) {
    return Jwts.builder()
        .claims(extraClaims)
        .subject(userDetails.getUsername())
        .issuedAt(new Date(System.currentTimeMillis()))
        .expiration(expiration)
        .signWith(signInKey, Jwts.SIG.HS256)
        .compact();
  }

  public boolean isTokenValid(String token, UserDetails userDetails) {
    final String username = extractUsername(token);
    return (username.equals(userDetails.getUsername())) && !isTokenExpired(token);
  }

  private boolean isTokenExpired(String token) {
    return extractExpiration(token).before(new Date());
  }

  private Date extractExpiration(String token) {
    return extractClaim(token, Claims::getExpiration);
  }

  private Claims extractAllClaims(String token) {
    return jwtParser.parseSignedClaims(token).getPayload();
  }
}
