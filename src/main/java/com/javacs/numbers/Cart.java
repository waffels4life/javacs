package com.javacs.numbers;

import org.jetbrains.annotations.Contract;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.UnmodifiableView;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Currency;
import java.util.List;
import java.util.Objects;

public final class Cart {
    private final Currency currency;
    private final List<Product> products = new ArrayList<>();

    public Cart(Currency currency) {
        this.currency = Objects.requireNonNull(currency, "currency");
    }

    public void add(Product product) {
        Objects.requireNonNull(product, "product");
        if (!product.currency().equals(currency))
            throw new IllegalArgumentException("currency mismatch");

        products.add(product);
    }

    @Contract(pure = true)
    public @NotNull @UnmodifiableView List<Product> getProducts() {
        return Collections.unmodifiableList(products);
    }

    public BigDecimal total() {
        BigDecimal sum = BigDecimal.ZERO.setScale(currency.getDefaultFractionDigits());

        for (Product product : products)
            sum = sum.add(product.price());

        return sum;
    }
}
