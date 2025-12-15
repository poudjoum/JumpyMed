package com.jumpy.JumpMed.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {
    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("JumpMed Health Telemedicine Backend")
                        .version("1.0")
                        .description("JumpMed project backend api")
                        .contact(new Contact().name("JumpMed Developer")
                                .email("poudjoumr@gmail.com"))
                );
    }
}
