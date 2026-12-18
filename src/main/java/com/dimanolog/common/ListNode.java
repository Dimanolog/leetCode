package com.dimanolog.common;

public class ListNode {
    public int val;
    public ListNode next;

    public ListNode(int x) {
        val = x;
        next = null;
    }

    public ListNode(int x, ListNode listNode) {
        val = x;
        next = listNode;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();

        sb.append(val);

        if (next != null) {
            sb.append(',');
            sb.append(next);
        }

        return sb.toString();
    }
}
