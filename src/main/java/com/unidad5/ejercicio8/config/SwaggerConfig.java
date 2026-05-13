package com.unidad5.ejercicio8.config;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.enums.SecuritySchemeType;
import io.swagger.v3.oas.annotations.info.Info;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.security.SecurityScheme;
import org.springframework.context.annotation.Configuration;

@Configuration
@OpenAPIDefinition(
    info = @Info(title = "API Turnos Medicos", version = "1.0"),
    security = @SecurityRequirement(name = "bearerAuth")
)
@SecurityScheme(
    name = "bearerAuth",
    type = SecuritySchemeType.HTTP,
    scheme = "bearer",
    bearerFormat = "JWT"
)

public class SwaggerConfig {



    /*
     * ESTRUCTURA GUIA
     *
     * Se agrega este archivo para mantener una organizacion parecida al proyecto
     * de referencia. Si mas adelante queres documentar la API, este package puede
     * alojar la configuracion de OpenAPI / Swagger.
     *
     * En esta entrega no se incorpora esa dependencia ni su implementacion.
     */
}
