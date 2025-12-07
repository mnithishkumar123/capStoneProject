package com.comcubs.capStoneProject.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.Contact;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("Employee Skills Management Service")
                        .version("1.0.0")
                        .description("REST API for managing employee profiles and their skills")
                        .contact(new Contact()
                                .name("Employee Skills Management Service")
                                .email("support@example.com")));
    }
}
