package Stack;

import java.util.ArrayDeque;
import java.util.Deque;

/**
 * LeetCode 32: Longest Valid Parentheses
 * https://leetcode.com/problems/longest-valid-parentheses/
 *
 * Time Complexity: O(N)
 * Space Complexity: O(N)
 */
public class LongestValidParentheses {
    public int longestValidParentheses(String s) {
        Deque<Integer> stack = new ArrayDeque<>();
        stack.push(-1);
        int maxLen = 0;

        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) == '(') {
                stack.push(i);
            } else {
                stack.pop();
                if (stack.isEmpty()) {
                    stack.push(i);
                } else {
                    maxLen = Math.max(maxLen, i - stack.peek());
                }
            }
        }
        return maxLen;
    }
}
