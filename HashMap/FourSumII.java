package HashMap;

import java.util.HashMap;
import java.util.Map;

/**
 * LeetCode 454: 4Sum II
 * https://leetcode.com/problems/4sum-ii/
 *
 * Time Complexity: O(N^2)
 * Space Complexity: O(N^2)
 */
public class FourSumII {
    public int fourSumCount(int[] nums1, int[] nums2, int[] nums3, int[] nums4) {
        Map<Integer, Integer> sumFreq = new HashMap<>();
        for (int a : nums1) {
            for (int b : nums2) {
                int sum = a + b;
                sumFreq.put(sum, sumFreq.getOrDefault(sum, 0) + 1);
            }
        }

        int count = 0;
        for (int c : nums3) {
            for (int d : nums4) {
                count += sumFreq.getOrDefault(-(c + d), 0);
            }
        }
        return count;
    }
}
