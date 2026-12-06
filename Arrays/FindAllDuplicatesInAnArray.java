package Arrays;

import java.util.ArrayList;
import java.util.List;

/**
 * LeetCode 442: Find All Duplicates in an Array
 * https://leetcode.com/problems/find-all-duplicates-in-an-array/
 *
 * Time Complexity: O(N)
 * Space Complexity: O(1) auxiliary space (in-place sign negation)
 */
public class FindAllDuplicatesInAnArray {
    public List<Integer> findDuplicates(int[] nums) {
        List<Integer> duplicates = new ArrayList<>();
        for (int i = 0; i < nums.length; i++) {
            int idx = Math.abs(nums[i]) - 1;
            if (nums[idx] < 0) {
                duplicates.add(idx + 1);
            } else {
                nums[idx] = -nums[idx];
            }
        }
        return duplicates;
    }
}
