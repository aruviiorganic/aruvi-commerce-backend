package com.aruvi.aruvibackend.config;

import io.swagger.v3.oas.models.ExternalDocumentation;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SwaggerConfig {

    @Bean
    public OpenAPI aruviOpenAPI() {

        return new OpenAPI()
                .info(new Info()
                        .title("Aruvi Organics API")
                        .description("Backend APIs for Aruvi Organics E-Commerce Application")
                        .version("1.0.0")
                        .contact(new Contact()
                                .name("Aruvi Organics")
                                .email("support@aruviorganics.com"))
                        .license(new License()
                                .name("Private API")))
                .externalDocs(new ExternalDocumentation()
                        .description("Aruvi Organics Documentation"));
    }
}