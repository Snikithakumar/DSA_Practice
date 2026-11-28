package HashMap;

import java.util.HashMap;
import java.util.Map;

/**
 * LeetCode 217: Contains Duplicate
 * Note: Checked if existing in repository; this adds HashMap frequency approach
 * https://leetcode.com/problems/contains-duplicate/
 *
 * Time Complexity: O(N)
 * Space Complexity: O(N)
 */
public class ContainsDuplicate {
    public boolean containsDuplicate(int[] nums) {
        java.util.HashSet<Integer> seen = new java.util.HashSet<>();
        for (int num : nums) {
            if (!seen.add(num)) {
                return true;
            }
        }
        return false;
    }
}
