package apirest.pawmatch.security;

import java.util.Date;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.JwtException;

@Service
public class JwtService {

    @Value("${jwt.secret}")
    private String secret;

    @Value("${jwt.expiration-minutes}")
    private long expirationMinutes;

    public String generarToken(Integer idCuenta, String correo, String rol, Integer idUsuario, Integer idProtectora) {
        var key = Keys.hmacShaKeyFor(secret.getBytes());
        var now = new Date();
        var exp = new Date(now.getTime() + expirationMinutes * 60_000);

        return Jwts.builder()
                .subject(correo)
                .claim("idCuenta", idCuenta)
                .claim("rol", rol)
                .claim("idUsuario", idUsuario)
                .claim("idProtectora", idProtectora)
                .issuedAt(now)
                .expiration(exp)
                .signWith(key)
                .compact();
    }
    
    public Claims extraerClaims(String token) {
        var key = Keys.hmacShaKeyFor(secret.getBytes());
        return Jwts.parser()
                .verifyWith(key)
                .build()
                .parseSignedClaims(token)
                .getPayload();
    }

    public boolean esTokenValido(String token) {
        try {
            extraerClaims(token);
            return true;
        } catch (JwtException | IllegalArgumentException e) {
            return false;
        }
    }
}