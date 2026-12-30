package com.example.solidpatterns;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;

@Configuration
public class ApplicationConfig {

    // Select the default algorithm. Replace with ExpressShippingStrategy
    // when the application should use express shipping by default.
    @Bean
    @Primary
    ShippingCostStrategy defaultShippingStrategy() {
        return new StandardShippingStrategy();
    }
}
