package Stack;

import java.util.ArrayDeque;
import java.util.Deque;

/**
 * LeetCode 1006: Clumsy Factorial
 * https://leetcode.com/problems/clumsy-factorial/
 *
 * Time Complexity: O(N)
 * Space Complexity: O(N)
 */
public class ClumsyFactorial {
    public int clumsy(int n) {
        Deque<Integer> stack = new ArrayDeque<>();
        stack.push(n);
        int opIndex = 0;

        for (int i = n - 1; i >= 1; i--) {
            int op = opIndex % 4;
            if (op == 0) {
                stack.push(stack.pop() * i);
            } else if (op == 1) {
                stack.push(stack.pop() / i);
            } else if (op == 2) {
                stack.push(i);
            } else {
                stack.push(-i);
            }
            opIndex++;
        }

        int total = 0;
        while (!stack.isEmpty()) {
            total += stack.pop();
        }
        return total;
    }
}
