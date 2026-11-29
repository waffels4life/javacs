package com.javacs.collections;

import com.javacs.projects.surrond.Surround;
import com.javacs.projects.surrond.Surrounder;

import java.util.HashSet;
import java.util.Set;

public final class JHashSet {
    /*
     * HashSet is an implementation of Set interface.
     *
     * [1] Does not allow duplicates values.
     * [2] Does maintain the main order of values.
     *
     * [NOTE] >> if two objects are equals, then their hash code should be the same.
     *        >> two objects with the same hash code may not be equal.
     *        >> a.equals(b) == true -> a.hashCode() == b.hashCode()
     */

    private void init() {

    }


    /**
     * Key concepts of HashSet:
     *
     * 1. HashSet implements the Set interface and does not allow duplicate elements.
     *
     * 2. HashSet does not guarantee the iteration order of its elements.
     *
     * 3. Basic operations such as add(), remove(), and contains()
     *    have O(1) average time complexity.
     *
     * 4. HashSet uses hashCode() to determine the hash-based location
     *    of an element and equals() to check for equality when necessary.
     *
     * 5. If two objects are equal according to equals(),
     *    they must have the same hashCode().
     *
     * 6. Objects with the same hashCode() are not necessarily equal.
     *    This situation is known as a hash collision.
     *
     * 7. In the standard OpenJDK implementation, HashSet internally
     *    uses a HashMap to store its elements as keys.
     *
     * 8. If a custom class does not override equals() and hashCode(),
     *    it inherits Object's implementations.
     *    By default, equals() compares object references rather than
     *    the logical contents of the objects.
     *
     * 9. To prevent logically duplicate objects from being stored
     *    in a HashSet, custom classes must correctly override
     *    both equals() and hashCode().
     *
     * 10. Average time complexity is O(1), while worst-case complexity
     *     can be O(n) depending on hash collisions and implementation details.
     *
     *    HashSet
     *    |
     *    v
     *    HashMap
     *    |
     *    v
     *    Node[] table
     *    |
     *    +---- Bucket 0
     *    +---- Bucket 1
     *    +---- Bucket 2
     *    +---- Bucket 3
     *    +---- ...
     *
     *
     * index = (capacity - 1) & hash;
     * capacity - 1 = 15
     * 15 = 00001111 (binary)
     *
     * Bucket 5
     *    |
     *    v
     * +--------+     +--------+
     * | Node A | --> | Node B |
     * +--------+     +--------+
     */

    private final Set<Integer> integerSet = new HashSet<>();

    private void whichNumberExist() {
        Surrounder surrounder = new Surround();

        integerSet.add(3);
        integerSet.add(5);
        integerSet.add(7);

        for (int i = 0; i < 10; i++) {
            if (integerSet.contains(i)) System.out.println(String.format("[%s]", i) + " was founded.");
            else System.out.println(String.format("[%s]", i) + " was not found in HashSet.");
        }
    }

    public static void main(String[] args) {
        JHashSet jHashSet = new JHashSet();
        jHashSet.whichNumberExist();
    }
}
