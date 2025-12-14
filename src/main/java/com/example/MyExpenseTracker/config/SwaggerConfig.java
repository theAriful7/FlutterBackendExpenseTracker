package com.example.MyExpenseTracker.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SwaggerConfig {

    @Bean
    public OpenAPI budgetAppOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("Budget Tracker API")
                        .description("A Simple Finance & Budget Management API built using Spring Boot")
                        .version("1.0.0"));
    }
}
