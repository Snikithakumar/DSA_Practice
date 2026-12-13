package Stack;

import java.util.ArrayDeque;
import java.util.Deque;

/**
 * LeetCode 2104: Sum of Subarray Ranges
 * https://leetcode.com/problems/sum-of-subarray-ranges/
 *
 * Time Complexity: O(N)
 * Space Complexity: O(N)
 */
public class SumOfSubarrayRanges {
    public long subArrayRanges(int[] nums) {
        int n = nums.length;
        long total = 0;
        Deque<Integer> stack = new ArrayDeque<>();

        // Subtract sum of subarray minimums
        for (int i = 0; i <= n; i++) {
            while (!stack.isEmpty() && (i == n || nums[stack.peek()] >= nums[i])) {
                int mid = stack.pop();
                int left = stack.isEmpty() ? -1 : stack.peek();
                total -= (long) nums[mid] * (mid - left) * (i - mid);
            }
            stack.push(i);
        }

        stack.clear();

        // Add sum of subarray maximums
        for (int i = 0; i <= n; i++) {
            while (!stack.isEmpty() && (i == n || nums[stack.peek()] <= nums[i])) {
                int mid = stack.pop();
                int left = stack.isEmpty() ? -1 : stack.peek();
                total += (long) nums[mid] * (mid - left) * (i - mid);
            }
            stack.push(i);
        }

        return total;
    }
}
