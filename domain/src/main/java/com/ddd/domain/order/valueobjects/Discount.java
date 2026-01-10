package com.ddd.domain.order.valueobjects;

public record Discount(double value) {
    public Discount {
        if(value < 0) {
            throw new IllegalArgumentException("Discount must be positive");
        }
    }

    public boolean isZero() {
        return value == 0;
    }
}
