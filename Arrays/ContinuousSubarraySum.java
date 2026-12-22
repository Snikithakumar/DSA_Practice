package Arrays;

import java.util.HashMap;
import java.util.Map;

/**
 * LeetCode 523: Continuous Subarray Sum
 * https://leetcode.com/problems/continuous-subarray-sum/
 *
 * Time Complexity: O(N)
 * Space Complexity: O(min(N, K))
 */
public class ContinuousSubarraySum {
    public boolean checkSubarraySum(int[] nums, int k) {
        Map<Integer, Integer> firstModIndex = new HashMap<>();
        firstModIndex.put(0, -1);

        int prefixMod = 0;
        for (int i = 0; i < nums.length; i++) {
            prefixMod = ((prefixMod + nums[i] % k) + k) % k;
            if (firstModIndex.containsKey(prefixMod)) {
                if (i - firstModIndex.get(prefixMod) >= 2) {
                    return true;
                }
            } else {
                firstModIndex.put(prefixMod, i);
            }
        }
        return false;
    }
}
