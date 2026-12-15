package com.javacs.numbers;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Currency;
import java.util.Objects;

public record Product(String name, BigDecimal price, Currency currency) {
    public Product {

        Objects.requireNonNull(name, "name");
        Objects.requireNonNull(price, "price");
        Objects.requireNonNull(currency, "currency");

        if (name.isBlank())
            throw new IllegalArgumentException("name must not be blank");

        if (price.signum() < 0)
            throw new IllegalArgumentException("price must not be negative");

        price = price.setScale(currency.getDefaultFractionDigits(), RoundingMode.HALF_EVEN);
    }
}

