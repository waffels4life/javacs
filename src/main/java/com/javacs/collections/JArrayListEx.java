package com.javacs.collections;

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import java.util.Objects;

public final class JArrayListEx {

    public JArrayListEx(List<Integer> integerList) {
        Objects.requireNonNull(integerList);
        if (integerList.isEmpty())
            throw new IllegalArgumentException();

        if (integerList.size() < 0)
            throw new NegativeArraySizeException();
    }

    public static void all_possible_formats(String[] items) {
        Objects.requireNonNull(items);
        String[] string_arr_with_placeholder = new String[0];
        int items_selector = 0;
        for (int i = 0; i < items.length; i++) {
            string_arr_with_placeholder = new String[items.length];
            string_arr_with_placeholder[i] = items[items_selector];

            System.out.println(Arrays.toString(string_arr_with_placeholder));

            for (int j = i - 1; j < string_arr_with_placeholder.length; j++) {
            }

        }
    }

    public String name_shorter(String name_first) {
        Objects.requireNonNull(name_first);
        String name = name_first.toLowerCase(Locale.ROOT);
        Objects.requireNonNull(name);
        return name;
    }

    public static void main(String[] args) {
        String[] strings = new String[]{"a", "b", "c"};
        all_possible_formats(strings);
    }
}
