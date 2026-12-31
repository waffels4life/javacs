package com.javacs.collections;

import java.util.Objects;

public class SinglyLinkedList<E> {
    private static class Node<E> {
        // reference to the element stored in this node
        private final E element;
        // reference to the subsequent node in the nodes list
        private Node<E> nextNode;

        // init new set of node with element and a unique pointer
        // to the next node address
        public Node(E element, Node<E> nextNode) {
            // elements cannot be null
            this.element = Objects.requireNonNull(element);
            // nullable; for tail which there is no other node to point at.
            this.nextNode = nextNode;
        }

        // return the element of the current selected node
        public E getCurrentNodeElement() {
            return this.element;
        }

        // return the subsequent of the next node
        // returns null if there is no other node in list
        public Node<E> getNextNode() {
            return this.nextNode;
        }

        // add a pointer to next node for selected node
        public void setNextNode(Node<E> nextNode) {
            this.nextNode = nextNode;
        }
    }

    // the head (first) node of the list (returns null if empty)
    private Node<E> head = null;

    // the tail (last) node of the list (return null if empty)
    private Node<E> tail = null;

    // init size of nodes array list
    private int size = 0;

    public int getSize() {
        return this.size;
    }

    public boolean isEmpty() {
        return this.size == 0;
    }

    public E getFirstNodeElement() {
        if (isEmpty()) return null;
        return this.head.getCurrentNodeElement();
    }

    public E getLastNodeElement() {
        if (isEmpty()) return null;
        return this.tail.getCurrentNodeElement();
    }

    public void addNodeToHead(E element) {
        this.head = new Node<>(element, head);

        // Special case: new node became tail too.
        if (isEmpty()) this.tail = this.head;
        this.size++;
    }

    public void addNodeToTail(E element) {
        Node<E> newest = new Node<>(element, null);
        if (isEmpty()) {
            this.head = newest;
        }
        else {
            tail.setNextNode(newest);
        }
        this.size++;
    }

    public E removeHead() {
        if (isEmpty()) {
            return null;
        }
        E nodeToRemove = this.head.getCurrentNodeElement();
        this.head = this.head.getNextNode();
        this.size--;

        if (isEmpty()) {
            this.tail = null;
        }

        return nodeToRemove;
    }
}
