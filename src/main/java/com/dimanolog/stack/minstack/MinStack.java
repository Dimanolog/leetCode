package com.dimanolog.stack.minstack;

public class MinStack {
    private Node head;
    private int minValue = Integer.MAX_VALUE;

    public MinStack() {

    }

    public void push(int value) {
        Node node = new Node(head, value);
        node.next = this.head;
        this.head = node;

        if (minValue > value) {
            minValue = value;
        }
    }

    public void pop() {
        if (head != null) {
            int val = head.val;
            if (val == minValue) {
                searchMinValue(head.next);
            }

            head = head.next;
        }
    }

    private void searchMinValue(Node node) {
        int minValue = Integer.MAX_VALUE;

        while (node != null) {
            if (minValue > node.val) {
                minValue = node.val;
            }
            node = node.next;
        }

        this.minValue = minValue;
    }

    public int top() {
        return head.val;
    }

    public int getMin() {
        return minValue;
    }

    private static class Node {
        private Node next;
        private int val;

        public Node(int val) {
            this.val = val;
        }

        public Node(Node next, int val) {
            this.next = next;
            this.val = val;
        }
    }

}
