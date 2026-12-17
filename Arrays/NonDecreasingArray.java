package Arrays;

/**
 * LeetCode 665: Non-decreasing Array
 * https://leetcode.com/problems/non-decreasing-array/
 *
 * Time Complexity: O(N)
 * Space Complexity: O(1)
 */
public class NonDecreasingArray {
    public boolean checkPossibility(int[] nums) {
        int modified = 0;
        for (int i = 1; i < nums.length; i++) {
            if (nums[i] < nums[i - 1]) {
                if (++modified > 1) {
                    return false;
                }
                if (i < 2 || nums[i - 2] <= nums[i]) {
                    nums[i - 1] = nums[i];
                } else {
                    nums[i] = nums[i - 1];
                }
            }
        }
        return true;
    }
}
