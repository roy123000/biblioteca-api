package com.biblioteca.api.config;

import com.biblioteca.api.entity.Rol;
import com.biblioteca.api.entity.Usuario;
import com.biblioteca.api.repository.RolRepository;
import com.biblioteca.api.repository.UsuarioRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class DataInitializer {

    @Bean
    CommandLineRunner initData(
            RolRepository rolRepository,
            UsuarioRepository usuarioRepository,
            PasswordEncoder passwordEncoder) {

        return args -> {

            Rol admin = rolRepository.findByNombre("ADMIN")
                    .orElseGet(() ->
                            rolRepository.save(new Rol("ADMIN"))
                    );

            Rol usuarioRol = rolRepository.findByNombre("USUARIO")
                    .orElseGet(() ->
                            rolRepository.save(new Rol("USUARIO"))
                    );

            if (!usuarioRepository.existsByUsername("admin")) {

                Usuario usuarioAdmin = new Usuario(
                        "admin",
                        passwordEncoder.encode("Admin123"),
                        "Administrador",
                        "admin@biblioteca.com",
                        admin
                );

                usuarioRepository.save(usuarioAdmin);
            }

            if (!usuarioRepository.existsByUsername("usuario")) {

                Usuario usuario = new Usuario(
                        "usuario",
                        passwordEncoder.encode("Usuario123"),
                        "Usuario Biblioteca",
                        "usuario@biblioteca.com",
                        usuarioRol
                );

                usuarioRepository.save(usuario);
            }
        };
    }
}