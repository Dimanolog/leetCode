package com.dimanolog.linkedlist.rotatelist;

import com.dimanolog.common.ListNode;

public class Solution {

    public ListNode rotateRight(ListNode head, int k) {
        if (head == null || head.next == null) {
            return head;
        }

        ListNode next = head;
        int length = 0;
        ListNode tail = null;

        while (next != null) {
            if (next.next == null) {
                tail = next;
            }
            next = next.next;
            length++;
        }

        tail.next = head;

        k = k % length;

        if (k == 0) {
            return head;
        }
        k = length - k - 1;
        next = head;

        while (k > 0) {
            next = next.next;
            k--;
        }

        head = next.next;
        next.next = null;

        return head;


    }

}
