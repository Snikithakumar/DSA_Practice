package HashMap;

import java.util.HashMap;
import java.util.Map;

/**
 * LeetCode 1748: Sum of Unique Elements
 * https://leetcode.com/problems/sum-of-unique-elements/
 *
 * Time Complexity: O(N)
 * Space Complexity: O(N)
 */
public class SumOfUniqueElements {
    public int sumOfUnique(int[] nums) {
        Map<Integer, Integer> freq = new HashMap<>();
        for (int num : nums) {
            freq.put(num, freq.getOrDefault(num, 0) + 1);
        }

        int sum = 0;
        for (Map.Entry<Integer, Integer> entry : freq.entrySet()) {
            if (entry.getValue() == 1) {
                sum += entry.getKey();
            }
        }
        return sum;
    }
}
