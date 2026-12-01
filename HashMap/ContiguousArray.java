package HashMap;

import java.util.HashMap;
import java.util.Map;

/**
 * LeetCode 525: Contiguous Array
 * https://leetcode.com/problems/contiguous-array/
 *
 * Time Complexity: O(N)
 * Space Complexity: O(N)
 */
public class ContiguousArray {
    public int findMaxLength(int[] nums) {
        Map<Integer, Integer> firstIndex = new HashMap<>();
        firstIndex.put(0, -1);

        int balance = 0;
        int maxLen = 0;

        for (int i = 0; i < nums.length; i++) {
            balance += (nums[i] == 1) ? 1 : -1;
            if (firstIndex.containsKey(balance)) {
                maxLen = Math.max(maxLen, i - firstIndex.get(balance));
            } else {
                firstIndex.put(balance, i);
            }
        }
        return maxLen;
    }
}
