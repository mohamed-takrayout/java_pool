package fr._42.reflection.classes;

import java.util.StringJoiner;

public class Car {

    private String model;
    private Double price;
    private Boolean electric;

    public Car() {
        this("Default model", 0.0, false);
    }

    public Car(String model, Double price, Boolean electric) {
        this.model = model;
        this.price = price;
        this.electric = electric;
    }

    public void discount(Double percent) {
        price *= (1 - percent / 100);
    }

    @Override
    public String toString() {
        return new StringJoiner(", ", "Car[", "]").add("model='" + model + "'")
                .add("price=" + price).add("electric=" + electric).toString();
    }
}
