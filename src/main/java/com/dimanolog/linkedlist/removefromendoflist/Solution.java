package com.dimanolog.linkedlist.removefromendoflist;

import com.dimanolog.common.ListNode;

public class Solution {

    public ListNode removeNthFromEnd(ListNode head, int n) {
        if (head == null) {
            return head;
        }
        ListNode dummyHead = new ListNode(0, head);
        ListNode next = head;
        int length = 0;

        while (next != null) {
            next = next.next;
            length++;
        }

        n = length - n;

        next = dummyHead;
        while (n > 0) {
            next = next.next;
            n--;
        }

        next.next = next.next.next;

        return dummyHead.next;
    }
}
