package com.example.demo.Security;
import com.example.demo.entity.Authority;
import com.example.demo.entity.Role;
import com.example.demo.entity.User;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import javax.crypto.SecretKey;
import java.time.Instant;
import java.util.*;

@Service
public class JwtService{
    private final SecretKey signingKey;
    private final long expirationSeconds;
    private final String issuer;

    public JwtService(
            @Value("${app.jwt.secret}") String secret,
            @Value("${app.jwt.expiration-seconds:3600}") long expirationSeconds,
            @Value("${app.jwt.issuer:demo-api}") String issuer) {

        this.signingKey = Keys.hmacShaKeyFor(Decoders.BASE64.decode(secret));
        this.expirationSeconds = expirationSeconds;
        this.issuer = issuer;
    }

    public String generateToken(User user){
        Instant now = Instant.now();
        Instant exp =  now.plusSeconds(expirationSeconds);

        List<String> roles = user.getRoles() == null ? List.of():
                user.getRoles().stream()
                        .map(Role::getName)
                        .filter(Objects::nonNull)
                        .toList();

        Set<String> authorities = new HashSet<>();
        if(user.getRoles() != null){
            for (Role r : user.getRoles()) {
                if (r.getAuthorities() != null){
                    for (Authority a : r.getAuthorities()){
                        if (a != null && a.getName() != null) authorities.add(a.getName());
                    }
                }
            }
        }
        Map<String,Object> claims = new HashMap<>();
        claims.put("roles", roles);
        claims.put("authorities", authorities);

        return Jwts.builder()
                .setIssuer(issuer)
                .setSubject(user.getUsername())
                .setIssuedAt(Date.from(now))
                .setExpiration(Date.from(exp))
                .addClaims(claims)
                .signWith(signingKey, SignatureAlgorithm.HS256)
                .compact();
    }

    public boolean isTokenValid(String token){
        try{
            parseClaims(token);
            return true;
        }catch (JwtException | IllegalArgumentException ex){
            return false;
        }
    }

    public Claims parseClaims(String token){
        return Jwts.parser()
                .verifyWith(signingKey)
                .build()
                .parseClaimsJws(token)
                .getPayload();
    }

    public String extractUsername(String token){
        return parseClaims(token).getSubject();
    }

    public long getExpirationEpochSeconds( String token){
        Date exp = parseClaims(token).getExpiration();
        return exp.toInstant().getEpochSecond();
    }



}
