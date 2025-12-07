package com.example.EcomerceUribe.config;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Contact;
import io.swagger.v3.oas.annotations.info.Info;
import org.springframework.context.annotation.Configuration;

@Configuration
@OpenAPIDefinition(
    info = @Info(
        title = "Ecomerce Uribe API",
        version = "1.0",
        description = "Documentación de la API para el proyecto de comercio electrónico con H2",
        contact = @Contact(name = "Equipo Ecomerce Uribe", email = "soporte@ecomerceuribe.com")
    )
)
public class OpenApiConfig {
}
