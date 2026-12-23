package Stack;

import java.util.ArrayDeque;
import java.util.Deque;

/**
 * LeetCode 2216: Minimum Deletions to Make Array Beautiful
 * https://leetcode.com/problems/minimum-deletions-to-make-array-beautiful/
 *
 * Time Complexity: O(N)
 * Space Complexity: O(N)
 */
public class MinimumDeletionsToMakeArrayBeautiful {
    public int minDeletion(int[] nums) {
        Deque<Integer> stack = new ArrayDeque<>();
        int deletions = 0;

        for (int num : nums) {
            if (stack.size() % 2 == 1 && stack.peek() == num) {
                deletions++;
            } else {
                stack.push(num);
            }
        }

        if (stack.size() % 2 == 1) {
            deletions++;
        }
        return deletions;
    }
}
