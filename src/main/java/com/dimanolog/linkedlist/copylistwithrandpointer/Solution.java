package com.dimanolog.linkedlist.copylistwithrandpointer;

import java.util.HashMap;
import java.util.Map;

public class Solution {

    private static final class Node {
        private int val;
        private Node next;
        private Node random;

        public Node(int val) {
            this.val = val;
        }
    }

    public Node copyRandomList(Node head) {
        Map<Node, Node> oldToNewMap = new HashMap<>();
        return doCopyRandomList(head, oldToNewMap);
    }

    public Node doCopyRandomList(Node node, Map<Node, Node> visited) {
        if (node == null) {
            return null;
        }

        Node copyNode = visited.get(node);

        if (copyNode != null) {
            return copyNode;
        }

        copyNode = new Node(node.val);
        visited.put(node, copyNode);

        copyNode.next = doCopyRandomList(node.next, visited);
        copyNode.random = doCopyRandomList(node.random, visited);

        return copyNode;

    }

}
