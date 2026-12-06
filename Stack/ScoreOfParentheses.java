package Stack;

import java.util.ArrayDeque;
import java.util.Deque;

/**
 * LeetCode 856: Score of Parentheses
 * https://leetcode.com/problems/score-of-parentheses/
 *
 * Time Complexity: O(N)
 * Space Complexity: O(N)
 */
public class ScoreOfParentheses {
    public int scoreOfParentheses(String s) {
        Deque<Integer> stack = new ArrayDeque<>();
        stack.push(0);

        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) == '(') {
                stack.push(0);
            } else {
                int inner = stack.pop();
                int outer = stack.pop();
                stack.push(outer + Math.max(2 * inner, 1));
            }
        }
        return stack.pop();
    }
}
