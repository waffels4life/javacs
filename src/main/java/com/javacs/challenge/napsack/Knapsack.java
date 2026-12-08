package com.javacs.challenge.napsack;

public final class Knapsack {

    private Knapsack() {}
    public record Item(int weight, int value) {
        public Item {
            if (weight <= 0)
                throw new IllegalArgumentException("Weight must be positive.");

            if (value < 0)
                throw new IllegalArgumentException("Value cannot be negative");
        }
    }

    public static int solve(Item[] items, int capacity) {
        if (items == null)
            throw new IllegalArgumentException("Items cannot be null");

        if (capacity < 0)
            throw new IllegalArgumentException("Capacity cannot be negative");

        int n = items.length;

        /*
                Capacity (j)
                  0   1   2   3   4   5
                +---+---+---+---+---+---+
        Item 0  | 0 | 0 | 0 | 0 | 0 | 0 |
                +---+---+---+---+---+---+
        Item 1  | 0 | 0 |12 |12 |12 |12 |
                +---+---+---+---+---+---+
        Item 2  | 0 |10 |12 |22 |22 |22 |
                +---+---+---+---+---+---+
        Item 3  | 0 |10 |12 |22 |30 |32 |
                +---+---+---+---+---+---+
        Item 4  | 0 |10 |15 |25 |30 |37 |
                +---+---+---+---+---+---+

                dp[i][j] = Maximum value using first i items
                           with knapsack capacity j.
        */
        int[][] dp = new int[n + 1][capacity + 1];

        for (int i = 1; i <= n; i++) {

            Item item = items[i - 1];

            for (int w = 0; w <= capacity; w++) {

                int exclude = dp[i - 1][w];

                if (item.weight() <= w) {

                    int include = item.value() + dp[i - 1][w - item.weight()];

                    dp[i][w] = Math.max(include, exclude);

                }
                else {
                    dp[i][w] = exclude;
                }
            }
        }

        return dp[n][capacity];
    }
}
