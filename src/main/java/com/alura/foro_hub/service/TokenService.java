package com.alura.foro_hub.service;

import com.alura.foro_hub.domain.usuario.Usuario;
import com.auth0.jwt.JWT;
import com.auth0.jwt.algorithms.Algorithm;
import java.time.Instant;
import java.time.temporal.ChronoUnit;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
public class TokenService {

    @Value("${api.security.token.secret}")
    private String secret;

    public String generarToken(Usuario usuario) {
        var algoritmo = Algorithm.HMAC256(secret);

        return JWT.create()
                .withIssuer("foro-hub")
                .withSubject(usuario.getUsername())
                .withExpiresAt(fechaExpiracion())
                .sign(algoritmo);
    }

    public String getSubject(String token) {
        var algoritmo = Algorithm.HMAC256(secret);
        return JWT.require(algoritmo)
                .withIssuer("foro-hub")
                .build()
                .verify(token)
                .getSubject();
    }

    private Instant fechaExpiracion() {
        return Instant.now().plus(2, ChronoUnit.HOURS);
    }
}
