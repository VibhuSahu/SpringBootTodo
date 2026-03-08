package com.Narwhals.TODO.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;

@Configuration
public class SwaggerUI {

    @Bean
    public OpenAPI CustomOpenAPI() {
        return new OpenAPI().info(
                new Info()
                        .title("Narwhals TODO API")
                        .version("1.0")
                        .description("API documentation for the Narwhals TODO application.")
                        .summary("Application for Practice TODO Oprations.")
                        .license(
                                new License()
                                        .name("MIT License")
                                        .url("https://opensource.org/licenses/MIT")
                        )
        );
    }

}
