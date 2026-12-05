package Stack;

import java.util.ArrayDeque;
import java.util.Deque;

/**
 * LeetCode 946: Validate Stack Sequences
 * https://leetcode.com/problems/validate-stack-sequences/
 *
 * Time Complexity: O(N)
 * Space Complexity: O(N)
 */
public class ValidateStackSequences {
    public boolean validateStackSequences(int[] pushed, int[] popped) {
        Deque<Integer> stack = new ArrayDeque<>();
        int popIdx = 0;

        for (int val : pushed) {
            stack.push(val);
            while (!stack.isEmpty() && stack.peek() == popped[popIdx]) {
                stack.pop();
                popIdx++;
            }
        }
        return stack.isEmpty();
    }
}
