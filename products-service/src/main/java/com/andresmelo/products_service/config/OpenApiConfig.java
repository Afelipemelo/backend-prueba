package com.andresmelo.products_service.config;

import io.swagger.v3.oas.models.Components;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.security.SecurityRequirement;
import io.swagger.v3.oas.models.security.SecurityScheme;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    private static final String SCHEME_NAME = "ApiKeyAuth";
    private static final String HEADER_NAME = "X-API-Key";

    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
                .components(new Components()
                        .addSecuritySchemes(SCHEME_NAME, createSecurityScheme()))
                .addSecurityItem(new SecurityRequirement().addList(SCHEME_NAME))
                .info(new Info()
                        .title("Inventory Service API")
                        .description("API para la gestión del inventario de productos. Requiere la clave de API ('X-API-Key') en los encabezados.")
                        .version("v1.0.0"));
    }

    private SecurityScheme createSecurityScheme() {
        return new SecurityScheme()
                .name(HEADER_NAME)
                .type(SecurityScheme.Type.APIKEY)
                .in(SecurityScheme.In.HEADER)
                .description("Introduce tu clave de API (X-API-Key)");
    }
}