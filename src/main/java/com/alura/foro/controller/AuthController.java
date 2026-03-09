package com.alura.foro.controller;

import com.alura.foro.dto.DatosLogin;
import com.alura.foro.dto.DatosTokenJWT;
import com.alura.foro.model.Usuario;
import com.alura.foro.security.TokenService;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/login")
public class AuthController {

    private final AuthenticationManager authenticationManager;
    private final TokenService tokenService;

    public AuthController(AuthenticationManager authenticationManager, TokenService tokenService) {
        this.authenticationManager = authenticationManager;
        this.tokenService = tokenService;
    }

    @PostMapping
    public DatosTokenJWT login(@RequestBody DatosLogin datos) {

        var authToken = new UsernamePasswordAuthenticationToken(datos.login(), datos.password());

        var authentication = authenticationManager.authenticate(authToken);

        var token = tokenService.generarToken((Usuario) authentication.getPrincipal());

        return new DatosTokenJWT(token);
    }
}