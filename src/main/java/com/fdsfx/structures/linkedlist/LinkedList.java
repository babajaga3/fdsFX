package com.fdsfx.structures.linkedlist;

import com.fdsfx.structures.DataStructure;

public class LinkedList implements DataStructure {
    private LinkedListNode<Integer> head;
    private LinkedListNode<Integer> tail;

    private int size;

    public LinkedList() {
        head = null;
        tail = null;
        size = 0;
    }

    public void add(int data) {
        if (head == null) {
            head = new LinkedListNode<>(data);
            tail = head;

            return;
        }

        LinkedListNode<Integer> newNode = new LinkedListNode<>(data);
        LinkedListNode<Integer> current = head;

        while (current.getNext() != null) {
            current = current.getNext();
        }

        current.setNext(newNode);

        tail = newNode;
        size++;
    }

    public int size() {
        return size;
    }

    public LinkedListNode<Integer> getHead() {
        return head;
    }

    public LinkedListNode<Integer> getTail() {
        return tail;
    }
}
