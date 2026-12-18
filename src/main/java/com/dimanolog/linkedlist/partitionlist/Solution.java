package com.dimanolog.linkedlist.partitionlist;

import com.dimanolog.common.ListNode;

public class Solution {

    public ListNode partition(ListNode head, int x) {
        // Создаем dummy-узлы для двух списков
        ListNode lessHead = new ListNode(0);
        ListNode greaterHead = new ListNode(0);

        // Указатели на текущий конец каждого из списков
        ListNode less = lessHead;
        ListNode greater = greaterHead;

        // Переменная для обхода оригинального списка
        ListNode curr = head;

        while (curr != null) {
            if (curr.val < x) {
                less.next = curr;
                less = less.next;
            } else {
                greater.next = curr;
                greater = greater.next;
            }

            curr = curr.next;
        }

        // Соединяем два списка вместе
        less.next = greaterHead.next;

        // ВАЖНО: Обнуляем указатель next у последнего узла большего списка.
        // Если этого не сделать, может возникнуть зацикливание (cycle),
        // так как исходный последний узел мог ссылаться на элемент из меньшего списка.
        greater.next = null;

        // Возвращаем голову собранного списка (пропуская dummy-узел)
        return lessHead.next;
    }
}
