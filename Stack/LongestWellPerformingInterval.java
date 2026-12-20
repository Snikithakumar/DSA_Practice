package Stack;

import java.util.ArrayDeque;
import java.util.Deque;

/**
 * LeetCode 1124: Longest Well-Performing Interval
 * https://leetcode.com/problems/longest-well-performing-interval/
 *
 * Time Complexity: O(N)
 * Space Complexity: O(N)
 */
public class LongestWellPerformingInterval {
    public int longestWPI(int[] hours) {
        int n = hours.length;
        int[] prefix = new int[n + 1];
        for (int i = 0; i < n; i++) {
            prefix[i + 1] = prefix[i] + (hours[i] > 8 ? 1 : -1);
        }

        Deque<Integer> stack = new ArrayDeque<>();
        for (int i = 0; i <= n; i++) {
            if (stack.isEmpty() || prefix[i] < prefix[stack.peek()]) {
                stack.push(i);
            }
        }

        int maxLen = 0;
        for (int j = n; j >= 0; j--) {
            while (!stack.isEmpty() && prefix[j] > prefix[stack.peek()]) {
                maxLen = Math.max(maxLen, j - stack.pop());
            }
        }
        return maxLen;
    }
}
