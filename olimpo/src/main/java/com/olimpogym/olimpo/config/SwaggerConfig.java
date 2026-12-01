package com.olimpogym.olimpo.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SwaggerConfig {

    // Título y descripción que se ven arriba en la página de Swagger
    @Bean
    public OpenAPI olimpoOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("Olimpo Gym API")
                        .description("API para gestionar planes, clientes, entrenadores, usuarios y membresías del gimnasio")
                        .version("1.0"));
    }
}
