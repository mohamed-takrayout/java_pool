package fr._42.reflection.classes;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

class CarTest {

    @Test
    void defaultConstructorInitializesDefaultValues() {
        assertEquals("Car[model='Default model', price=0.0, electric=false]", new Car().toString());
    }

    @Test
    void constructorAndDiscountUpdateCar() {
        Car car = new Car("Roadster", 50_000.0, true);

        car.discount(10.0);

        assertEquals("Car[model='Roadster', price=45000.0, electric=true]", car.toString());
    }
}
