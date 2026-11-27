package com.dimanolog.tree.preordertraversal;

import com.dimanolog.common.TreeNode;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Solution {

    public List<Integer> preorderTraversal(TreeNode root) {
        if (root == null) {
            return Collections.emptyList();
        }

        List<Integer> numList = new ArrayList<>();

        preorderTraversal(root, numList);

        return numList;
    }

    private void preorderTraversal(TreeNode node, List<Integer> numList) {
        if (node == null) {
            return;
        }
        numList.add(node.val);
        preorderTraversal(node.left, numList);
        preorderTraversal(node.right, numList);

    }
}
