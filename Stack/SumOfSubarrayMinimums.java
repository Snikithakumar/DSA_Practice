package Stack;

import java.util.ArrayDeque;
import java.util.Deque;

/**
 * LeetCode 907: Sum of Subarray Minimums
 * https://leetcode.com/problems/sum-of-subarray-minimums/
 *
 * Time Complexity: O(N)
 * Space Complexity: O(N)
 */
public class SumOfSubarrayMinimums {
    public int sumSubarrayMins(int[] arr) {
        int mod = 1_000_000_007;
        int n = arr.length;
        Deque<Integer> stack = new ArrayDeque<>();
        long sum = 0;

        for (int i = 0; i <= n; i++) {
            while (!stack.isEmpty() && (i == n || arr[stack.peek()] >= arr[i])) {
                int mid = stack.pop();
                int left = stack.isEmpty() ? -1 : stack.peek();
                long count = (long) (mid - left) * (i - mid);
                sum = (sum + count * arr[mid]) % mod;
            }
            stack.push(i);
        }

        return (int) sum;
    }
}
