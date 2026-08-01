package com.diligent.expenseTracker.configuration;

import io.swagger.v3.oas.models.ExternalDocumentation;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI expenseTrackerOpenAPI() {

        return new OpenAPI()
                .info(new Info()
                        .title("Smart Expense Tracker API")
                        .description("REST API for managing personal expenses")
                        .version("1.0.0")
                        .contact(new Contact()
                                .name("Harshith")
                                .email("Harshith.akkati@gmail.com"))

                        .description("Project Repository"));
    }
}