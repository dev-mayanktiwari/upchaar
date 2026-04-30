package tech.mayanktiwari.upchaar.security;

import static tech.mayanktiwari.upchaar.common.constants.GeneralConstants.EMAIL;
import static tech.mayanktiwari.upchaar.common.constants.GeneralConstants.ROLE;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import java.util.Date;
import javax.crypto.SecretKey;
import lombok.AccessLevel;
import lombok.experimental.FieldDefaults;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import tech.mayanktiwari.upchaar.entity.User;

@Component
@FieldDefaults(level = AccessLevel.PRIVATE)
public class JwtService {

    @Value("${jwt.secret}")
    String secret;

    @Value("${jwt.expiry-minutes}")
    int expiryMinutes;

    SecretKey key() {
        return Keys.hmacShaKeyFor(secret.getBytes());
    }

    public String generateToken(User user) {
        return Jwts.builder()
            .subject(user.getId())
            .claim(ROLE, user.getRole().name())
            .claim(EMAIL, user.getEmail())
            .issuedAt(new Date())
            .expiration(new Date(System.currentTimeMillis() + (long) expiryMinutes * 60 * 1000))
            .signWith(key())
            .compact();
    }

    public Claims extractClaims(String token) {
        return Jwts.parser().verifyWith(key()).build().parseSignedClaims(token).getPayload();
    }

    public String extractUserId(String token) {
        return extractClaims(token).getSubject();
    }

    public String extractEmail(String token) {
        return extractClaims(token).get(EMAIL, String.class);
    }

    public boolean isValid(String token) {
        try {
            extractClaims(token);
            return true;
        } catch (JwtException e) {
            return false;
        }
    }
}
