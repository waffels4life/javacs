package com.javacs.numbers;

import org.jetbrains.annotations.NotNull;

import java.util.Currency;
import java.util.List;
import java.util.Objects;

public record Money(long minorUnits, Currency currency) {

    public Money {
        Objects.requireNonNull(currency, "currency");
        if (minorUnits < 0) {
            throw new IllegalArgumentException("amount must not be negative");
        }
    }

    public static Money zero(Currency currency) {
        return new Money(0L, currency);
    }

    public Money plus(Money other) {
        Objects.requireNonNull(other, "other");
        if (!currency.equals(other.currency)) {
            throw new IllegalArgumentException("currency mismatch");
        }
        return new Money(Math.addExact(minorUnits, other.minorUnits), currency);
    }

    public static Money sum(Currency currency, List<Money> items) {
        Money total = zero(currency);
        for (Money item : items) {
            total = total.plus(item);
        }
        return total;
    }

    @Override public @NotNull String toString() {
        int digits = currency.getDefaultFractionDigits();
        long divisor = (long) Math.pow(10, digits);
        if (digits == 0) {
            return minorUnits + " " + currency.getCurrencyCode();
        }
        return (minorUnits / divisor)
                + "."
                + String.format("%0" + digits + "d", minorUnits % divisor)
                + " "
                + currency.getCurrencyCode();
    }
}
