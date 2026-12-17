package Stack;

/**
 * LeetCode 1673: Find the Most Competitive Subsequence
 * https://leetcode.com/problems/find-the-most-competitive-subsequence/
 *
 * Time Complexity: O(N)
 * Space Complexity: O(K)
 */
public class FindTheMostCompetitiveSubsequence {
    public int[] mostCompetitive(int[] nums, int k) {
        int n = nums.length;
        int[] stack = new int[k];
        int top = 0;

        for (int i = 0; i < n; i++) {
            int num = nums[i];
            while (top > 0 && stack[top - 1] > num && (top - 1 + n - i) >= k) {
                top--;
            }
            if (top < k) {
                stack[top++] = num;
            }
        }
        return stack;
    }
}
