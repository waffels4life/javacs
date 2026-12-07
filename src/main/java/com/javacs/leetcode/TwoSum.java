package com.javacs.leetcode;

import org.jetbrains.annotations.Contract;
import org.jetbrains.annotations.NotNull;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

/*
 * 1. Two Sum - https://leetcode.com/problems/two-sum/
 *
 * You are given an array of integers nums and an integer target, return indices of the two numbers such that they add up to target.
 *
 * You may assume that each input would have exactly one solution, and you may not use the same element twice.
 *
 * You can return the answer in any order.
 *
 *
 * Input:
 * int[] nums = new int[]{2, 7, 11, 15};
 * int target = 9;
 * Output: [0,1]
 */
public class TwoSum {

    @Contract("_, _ -> new")
    public static int @NotNull [] solution(int @NotNull [] array, int target) {

        final Map<Integer, Integer> map = new HashMap<>();

        for (int i = 0; i < array.length; i++) {

            int otherPair = target - array[i];
            Integer previousIndex = map.get(otherPair);

            if (previousIndex != null)
                return new int[]{previousIndex, i};

            map.put(array[i], i);
        }

        return new int[]{};
    }

    public static void main(String[] args) {
        int[] answer = TwoSum.solution(new int[]{3, 2, 4}, 6);
        Arrays.stream(answer).forEach(System.out::println);
    }
}
