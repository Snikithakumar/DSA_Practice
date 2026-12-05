package Arrays;

/**
 * LeetCode 485: Max Consecutive Ones
 * https://leetcode.com/problems/max-consecutive-ones/
 *
 * Time Complexity: O(N)
 * Space Complexity: O(1)
 */
public class MaxConsecutiveOnes {
    public int findMaxConsecutiveOnes(int[] nums) {
        int current = 0;
        int maxCount = 0;
        for (int num : nums) {
            if (num == 1) {
                current++;
                if (current > maxCount) {
                    maxCount = current;
                }
            } else {
                current = 0;
            }
        }
        return maxCount;
    }
}
