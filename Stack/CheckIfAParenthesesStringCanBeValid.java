package Stack;

import java.util.ArrayDeque;
import java.util.Deque;

/**
 * LeetCode 2116: Check if a Parentheses String Can Be Valid
 * https://leetcode.com/problems/check-if-a-parentheses-string-can-be-valid/
 *
 * Time Complexity: O(N)
 * Space Complexity: O(N)
 */
public class CheckIfAParenthesesStringCanBeValid {
    public boolean canBeValid(String s, String locked) {
        int n = s.length();
        if (n % 2 != 0) {
            return false;
        }

        Deque<Integer> openIndices = new ArrayDeque<>();
        Deque<Integer> unlockedIndices = new ArrayDeque<>();

        for (int i = 0; i < n; i++) {
            if (locked.charAt(i) == '0') {
                unlockedIndices.push(i);
            } else if (s.charAt(i) == '(') {
                openIndices.push(i);
            } else {
                if (!openIndices.isEmpty()) {
                    openIndices.pop();
                } else if (!unlockedIndices.isEmpty()) {
                    unlockedIndices.pop();
                } else {
                    return false;
                }
            }
        }

        while (!openIndices.isEmpty() && !unlockedIndices.isEmpty()
                && openIndices.peek() < unlockedIndices.peek()) {
            openIndices.pop();
            unlockedIndices.pop();
        }
        return openIndices.isEmpty();
    }
}
