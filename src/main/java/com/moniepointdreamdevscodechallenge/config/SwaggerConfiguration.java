package com.moniepointdreamdevscodechallenge.config;

import io.swagger.v3.oas.annotations.enums.SecuritySchemeType;
import io.swagger.v3.oas.annotations.security.SecurityScheme;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
@SecurityScheme(
        name = "Bearer Authentication",
        type = SecuritySchemeType.HTTP,
        bearerFormat = "JWT",
        scheme = "bearer"
)
public class SwaggerConfiguration {
    @Bean
    public OpenAPI MerchantActivityOpenAPIConfiguration() {
        return new OpenAPI()
                .info(new Info()
                        .title("Moniepoint Merchant Analytics API")
                        .description("A REST API for analyzing merchant activity data across Moniepoint's product ecosystem. " +
                                "It Provides insights into merchant behavior, product adoption, transaction volumes, " +
                                "KYC conversion funnels, and others")
                        .version("1.0"));

    }
}
