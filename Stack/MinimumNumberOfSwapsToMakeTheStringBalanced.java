package Stack;

import java.util.ArrayDeque;
import java.util.Deque;

/**
 * LeetCode 1963: Minimum Number of Swaps to Make the String Balanced
 * https://leetcode.com/problems/minimum-number-of-swaps-to-make-the-string-balanced/
 *
 * Time Complexity: O(N)
 * Space Complexity: O(N)
 */
public class MinimumNumberOfSwapsToMakeTheStringBalanced {
    public int minSwaps(String s) {
        Deque<Character> stack = new ArrayDeque<>();
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (c == '[') {
                stack.push(c);
            } else if (!stack.isEmpty()) {
                stack.pop();
            }
        }
        return (stack.size() + 1) / 2;
    }
}
