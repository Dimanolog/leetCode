package com.dimanolog.stack.minstack;

public class MinStackV2 {
    private Node head;
    private MinNode minHead;

    public MinStackV2() {

    }

    public void push(int value) {
        Node node = new Node(head, value);
        node.next = this.head;
        this.head = node;

        if (minHead != null) {
            if (minHead.val > value) {
                minHead = new MinNode(value, minHead);
            } else if (minHead.val == value) {
                minHead.count++;
            }
        } else {
            minHead = new MinNode(value, minHead);
        }
    }

    public void pop() {
        if (head != null) {
            int val = head.val;

            head = head.next;

            if (val == minHead.val) {
                if (minHead.count == 0) {
                    minHead = minHead.next;
                }else {
                    minHead.count--;
                }
            }
        }
    }


    public int top() {
        return head.val;
    }

    public int getMin() {
        return minHead.val;
    }

    private static class MinNode {
        private MinNode next;
        private int count;
        private int val;

        public MinNode(int value, MinNode minHead) {
            this.val = value;
            this.next = minHead;
        }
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
