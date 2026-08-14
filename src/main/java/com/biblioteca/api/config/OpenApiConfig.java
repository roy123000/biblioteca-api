package com.biblioteca.api.config;

import io.swagger.v3.oas.models.Components;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.security.SecurityRequirement;
import io.swagger.v3.oas.models.security.SecurityScheme;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI bibliotecaOpenAPI() {

        final String esquemaSeguridad = "BearerAuth";

        return new OpenAPI()
                .info(new Info()
                        .title("Biblioteca API")
                        .description(
                                "API REST para la gestión de una biblioteca " +
                                "con autenticación JWT y roles ADMIN/USUARIO."
                        )
                        .version("1.0.0"))
                .addSecurityItem(
                        new SecurityRequirement()
                                .addList(esquemaSeguridad)
                )
                .components(
                        new Components()
                                .addSecuritySchemes(
                                        esquemaSeguridad,
                                        new SecurityScheme()
                                                .name(esquemaSeguridad)
                                                .type(SecurityScheme.Type.HTTP)
                                                .scheme("bearer")
                                                .bearerFormat("JWT")
                                                .description(
                                                        "Ingrese el token JWT obtenido " +
                                                        "desde POST /api/auth/login"
                                                )
                                )
                );
    }
}