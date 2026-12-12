package Arrays;

/**
 * LeetCode 287: Find the Duplicate Number
 * https://leetcode.com/problems/find-the-duplicate-number/
 *
 * Time Complexity: O(N)
 * Space Complexity: O(1)
 */
public class FindTheDuplicateNumber {
    public int findDuplicate(int[] nums) {
        int slow = nums[0];
        int fast = nums[0];

        do {
            slow = nums[slow];
            fast = nums[nums[fast]];
        } while (slow != fast);

        slow = nums[0];
        while (slow != fast) {
            slow = nums[slow];
            fast = nums[fast];
        }
        return slow;
    }
}
