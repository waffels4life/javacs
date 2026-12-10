package com.javacs.leetcode;

import java.util.ArrayList;
import java.util.List;

public final class AddTwoNumbers {

    static class ListNode {
        private final int value;
        private ListNode next = null;
        public ListNode(int value) {
            this.value = value;
        }
        public ListNode(int value, ListNode next) {
            this.value = value;
            this.next = next;
        }

        public int getValue() {
            return value;
        }

        public ListNode getNext() {
            return next;
        }

        private static final List<Integer> integerList1 = new ArrayList<>();
        private static final List<Integer> integerList2 = new ArrayList<>();
        public static void solution(ListNode listNode1, ListNode listNode2) {

            ListNode nextNode1 = listNode1.getNext();
            integerList1.add(listNode1.getValue());

            while (nextNode1 != null) {
                integerList1.add(nextNode1.getValue());
                nextNode1 = nextNode1.getNext();
            }

            ListNode nextNode2 = listNode2.getNext();
            integerList2.add(listNode2.getValue());

            while (nextNode2 != null) {
                integerList2.add(nextNode2.getValue());
                nextNode2 = nextNode2.getNext();
            }

            var sumArray = addTwoArrays();
            var carryFixArray = fixCarryDigit(sumArray);

            System.out.println(carryFixArray.reversed());
        }

        private static List<Integer> addTwoArrays() {
            List<Integer> sumList = new ArrayList<>();
            for (int i = 0; i < integerList1.size(); i++)
                sumList.add(integerList1.get(i) + integerList2.get(i));

            return sumList;
        }

        private static List<Integer> fixCarryDigit(List<Integer> list) {

            int carry = 0;

            for (int i = list.size() - 1; i > 0; i--) {
                int value = list.get(i);
                while (value >= 10) {
                    carry = carry + 1;
                    value -= 10;
                    if (value < 10) list.set(i, value);
                }
                if (carry != 0) {
                    list.set(Math.max(i - 1, 0), list.get(Math.max(i - 1, 0)) + carry);
                }
            }
            return list;
        }

        public static void main(String[] args) {
            var listNode1 = new ListNode(2, new ListNode(4, new ListNode(3)));
            var listNode2 = new ListNode(5, new ListNode(6, new ListNode(4)));
            solution(listNode1, listNode2);
        }
    }
}
