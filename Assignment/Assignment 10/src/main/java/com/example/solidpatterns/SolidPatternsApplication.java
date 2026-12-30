package com.example.solidpatterns;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class SolidPatternsApplication {
    public static void main(String[] args) {
        SpringApplication.run(SolidPatternsApplication.class, args);
    }

    @Bean
    CommandLineRunner demonstrate(ShippingService shippingService,
                                  OrderApplicationService orderService) {
        return args -> {
            System.out.println("Standard shipping for 2 kg: " +
                    shippingService.calculate(2.0));
            orderService.placeOrder(new Order("ORD-101", "Notebook", 2));
        };
    }
}
