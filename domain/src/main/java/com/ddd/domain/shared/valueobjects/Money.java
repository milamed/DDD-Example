package com.ddd.domain.shared.valueobjects;

import java.math.BigDecimal;
import java.util.Currency;
import java.util.Objects;

public record Money(BigDecimal value, Currency currency) {
    public Money {
        Objects.requireNonNull(value, "OrderId cannot be null");
    }

    public static Money create(BigDecimal value, Currency currency) {
        return new Money(value, currency);
    }

    @Override
    public String toString() {
        return value.toString() + " " + currency.toString();
    }
}
