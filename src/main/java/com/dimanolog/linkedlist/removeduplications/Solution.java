package com.dimanolog.linkedlist.removeduplications;

import com.dimanolog.common.ListNode;

public class Solution {

    public static void main(String[] args) {

        Solution solution = new Solution();

        ListNode head = new ListNode(5);
        head = new ListNode(4, head);
        head = new ListNode(4, head);
        head = new ListNode(3, head);
        head = new ListNode(3, head);
        head = new ListNode(2, head);
        head = new ListNode(1, head);

        solution.deleteDuplicates(head);

        System.out.println(head);

    }

    public ListNode deleteDuplicates(ListNode head) {

        ListNode dummyHead = new ListNode(Integer.MAX_VALUE, head);
        ListNode current = head;
        ListNode prev = dummyHead;

        while (current != null) {
            if (current.next != null && current.val == current.next.val) {
                while (current.next != null && current.val == current.next.val) {
                    current = current.next;
                }
                prev.next = current.next;

            } else {
                prev = current;
            }
            current = current.next;
        }

        return dummyHead.next;
    }

}
