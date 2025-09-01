package com.taalpe.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import io.swagger.v3.oas.models.servers.Server;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

@Configuration
public class SwaggerConfig {

    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
                .servers(List.of(
                        new Server().url("http://localhost:8080/taalpe").description("Development Server")
                ))
                .info(new Info()
                        .title("TaalPe API")
                        .description("Video Platform Backend API for TaalPe - A comprehensive video sharing platform")
                        .version("1.0.0")
                        .contact(new Contact()
                                .name("TaalPe Team")
                                .email("dev@taalpe.com")
                                .url("https://taalpe.com"))
                        .license(new License()
                                .name("MIT License")
                                .url("https://opensource.org/licenses/MIT"))
                );
    }
}
