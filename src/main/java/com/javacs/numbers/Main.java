package com.javacs.numbers;

import java.math.BigDecimal;
import java.util.Currency;
import java.util.List;

public final class Main {

    public static void main(String[] args) {
        Currency usd = Currency.getInstance("USD");

        List<Money> prices = List.of(
                new Money(30, usd),
                new Money(20, usd),
                new Money(40, usd)
        );

        System.out.println(Money.sum(usd, prices));   // 0.90 USD
    }
}
