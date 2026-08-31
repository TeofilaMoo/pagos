package com.teofila.pagos.config;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Info;
import io.swagger.v3.oas.annotations.info.Contact;
import org.springframework.context.annotation.Configuration;

@Configuration
@OpenAPIDefinition(
        info = @Info(
                title = "Microservicio de Pagos",
                version = "1.0.0",
                description = "API para procesamiento de pagos y control de estatus.",
                contact = @Contact(name = "Soporte Teofila", email = "soporte@teofila.com")
        )
)
public class SwaggerConfig {
}
