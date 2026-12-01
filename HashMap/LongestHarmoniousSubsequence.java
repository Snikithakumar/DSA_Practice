package HashMap;

import java.util.HashMap;
import java.util.Map;

/**
 * LeetCode 594: Longest Harmonious Subsequence
 * https://leetcode.com/problems/longest-harmonious-subsequence/
 *
 * Time Complexity: O(N)
 * Space Complexity: O(N)
 */
public class LongestHarmoniousSubsequence {
    public int findLHS(int[] nums) {
        Map<Integer, Integer> freq = new HashMap<>();
        for (int num : nums) {
            freq.put(num, freq.getOrDefault(num, 0) + 1);
        }

        int longest = 0;
        for (Map.Entry<Integer, Integer> entry : freq.entrySet()) {
            int key = entry.getKey();
            if (freq.containsKey(key + 1)) {
                longest = Math.max(longest, entry.getValue() + freq.get(key + 1));
            }
        }
        return longest;
    }
}
