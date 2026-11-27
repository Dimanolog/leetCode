package com.dimanolog.twopointers.mostwater;


public class Solution {

    public int maxArea(int[] height) {
        int len = height.length;

        if (len < 2) {
            return len;
        }

        int right = len - 1;
        int left = 0;
        int maxWater = 0;

        while (left < right) {
            int leftH = height[left];
            int rightH = height[right];


            if (rightH > leftH) {
                maxWater = Math.max(maxWater, leftH * (right - left));
                left++;
            } else {
                maxWater = Math.max(maxWater, rightH * (right - left));
                right--;
            }
        }

        return maxWater;


    }
}
