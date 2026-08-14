package com.biblioteca.api.controller;

import com.biblioteca.api.dto.LoginRequest;
import com.biblioteca.api.dto.LoginResponse;
import com.biblioteca.api.entity.Usuario;
import com.biblioteca.api.security.JwtService;
import com.biblioteca.api.service.UsuarioService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final AuthenticationManager authenticationManager;
    private final UsuarioService usuarioService;
    private final JwtService jwtService;

    public AuthController(
            AuthenticationManager authenticationManager,
            UsuarioService usuarioService,
            JwtService jwtService) {

        this.authenticationManager = authenticationManager;
        this.usuarioService = usuarioService;
        this.jwtService = jwtService;
    }

    @PostMapping("/login")
    public ResponseEntity<LoginResponse> login(
            @Valid @RequestBody LoginRequest request) {

        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        request.getUsername(),
                        request.getPassword()
                )
        );

        Usuario usuario = usuarioService.buscarPorUsername(
                request.getUsername()
        );

        String rol = usuario.getRol().getNombre();

        String token = jwtService.generarToken(
                usuario.getUsername(),
                rol
        );

        LoginResponse response = new LoginResponse(
                token,
                usuario.getUsername(),
                rol
        );

        return ResponseEntity.ok(response);
    }
}