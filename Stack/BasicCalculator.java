package Stack;

import java.util.ArrayDeque;
import java.util.Deque;

/**
 * LeetCode 224: Basic Calculator
 * https://leetcode.com/problems/basic-calculator/
 *
 * Time Complexity: O(N)
 * Space Complexity: O(N)
 */
public class BasicCalculator {
    public int calculate(String s) {
        Deque<Integer> stack = new ArrayDeque<>();
        int result = 0;
        int num = 0;
        int sign = 1;

        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (Character.isDigit(c)) {
                num = num * 10 + (c - '0');
            } else if (c == '+') {
                result += sign * num;
                num = 0;
                sign = 1;
            } else if (c == '-') {
                result += sign * num;
                num = 0;
                sign = -1;
            } else if (c == '(') {
                stack.push(result);
                stack.push(sign);
                result = 0;
                sign = 1;
            } else if (c == ')') {
                result += sign * num;
                num = 0;
                result *= stack.pop(); // previous sign
                result += stack.pop(); // previous result
            }
        }
        return result + sign * num;
    }
}
