package Arrays;

/**
 * LeetCode 45: Jump Game II
 * https://leetcode.com/problems/jump-game-ii/
 *
 * Time Complexity: O(N)
 * Space Complexity: O(1)
 */
public class JumpGameII {
    public int jump(int[] nums) {
        int jumps = 0;
        int currentEnd = 0;
        int farthest = 0;

        for (int i = 0; i < nums.length - 1; i++) {
            farthest = Math.max(farthest, i + nums[i]);
            if (i == currentEnd) {
                jumps++;
                currentEnd = farthest;
            }
        }
        return jumps;
    }
}
