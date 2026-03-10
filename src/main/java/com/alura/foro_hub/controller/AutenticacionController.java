package com.alura.foro_hub.controller;

import com.alura.foro_hub.domain.autenticacion.DatosAutenticacion;
import com.alura.foro_hub.domain.autenticacion.DatosTokenJWT;
import com.alura.foro_hub.domain.usuario.Usuario;
import com.alura.foro_hub.service.TokenService;
import jakarta.validation.Valid;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/login")
public class AutenticacionController {

    private final AuthenticationManager authenticationManager;
    private final TokenService tokenService;

    public AutenticacionController(AuthenticationManager authenticationManager, TokenService tokenService) {
        this.authenticationManager = authenticationManager;
        this.tokenService = tokenService;
    }

    @PostMapping
    public DatosTokenJWT autenticar(@RequestBody @Valid DatosAutenticacion datosAutenticacion) {
        var authToken = new UsernamePasswordAuthenticationToken(
                datosAutenticacion.username(),
                datosAutenticacion.password()
        );

        var authentication = authenticationManager.authenticate(authToken);
        String token = tokenService.generarToken((Usuario) authentication.getPrincipal());

        return new DatosTokenJWT(token);
    }
}
