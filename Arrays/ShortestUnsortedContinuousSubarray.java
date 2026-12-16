package Arrays;

/**
 * LeetCode 581: Shortest Unsorted Continuous Subarray
 * https://leetcode.com/problems/shortest-unsorted-continuous-subarray/
 *
 * Time Complexity: O(N)
 * Space Complexity: O(1)
 */
public class ShortestUnsortedContinuousSubarray {
    public int findUnsortedSubarray(int[] nums) {
        int n = nums.length;
        int end = -1;
        int max = nums[0];

        for (int i = 1; i < n; i++) {
            if (nums[i] < max) {
                end = i;
            } else {
                max = nums[i];
            }
        }

        if (end == -1) {
            return 0;
        }

        int start = 0;
        int min = nums[n - 1];
        for (int i = n - 2; i >= 0; i--) {
            if (nums[i] > min) {
                start = i;
            } else {
                min = nums[i];
            }
        }

        return end - start + 1;
    }
}
