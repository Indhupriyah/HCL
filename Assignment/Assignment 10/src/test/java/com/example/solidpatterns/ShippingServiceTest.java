package com.example.solidpatterns;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class ShippingServiceTest {

    @Test
    void usesStandardShippingAlgorithm() {
        ShippingService service = new ShippingService(new StandardShippingStrategy());
        assertEquals(60.0, service.calculate(2.0));
    }

    @Test
    void usesExpressShippingAlgorithm() {
        ShippingService service = new ShippingService(new ExpressShippingStrategy());
        assertEquals(120.0, service.calculate(2.0));
    }

    @Test
    void rejectsInvalidWeight() {
        ShippingService service = new ShippingService(new StandardShippingStrategy());
        assertThrows(IllegalArgumentException.class, () -> service.calculate(0));
    }
}
