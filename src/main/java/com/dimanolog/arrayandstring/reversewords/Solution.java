package com.dimanolog.arrayandstring.reversewords;

/**
 * Given an input string s, reverse the order of the words.
 * <p>
 * A word is defined as a sequence of non-space characters. The words in s will be separated by at least one space.
 * <p>
 * Return a string of the words in reverse order concatenated by a single space.
 * <p>
 * Note that s may contain leading or trailing spaces or multiple spaces between two words. The returned string should only have a single space separating the words. Do not include any extra spaces.
 * <p>
 * <p>
 * <p>
 * Example 1:
 * <p>
 * Input: s = "the sky is blue"
 * Output: "blue is sky the"
 * <p>
 * Example 2:
 * <p>
 * Input: s = "  hello world  "
 * Output: "world hello"
 * Explanation: Your reversed string should not contain leading or trailing spaces.
 * <p>
 * Example 3:
 * <p>
 * Input: s = "a good   example"
 * Output: "example good a"
 * Explanation: You need to reduce multiple spaces between two words to a single space in the reversed string.
 */
public class Solution {

    public String reverseWords(String s) {
        StringBuilder sb = new StringBuilder(s.length());

        int end = s.length() - 1;
        int start;
        while (end >= 0) {
            char endChar = s.charAt(end);

            if (endChar == ' ') {
                end--;
                continue;
            }

            start = end;

            while (start >= 0 && s.charAt(start) != ' ') {
                start--;
            }

            if (sb.length() > 0) {
                sb.append(' ');
            }

            sb.append(s, start + 1, end + 1);
            end = start -1;
        }

        return sb.toString();
    }

}



