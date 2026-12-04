package HashMap;

import java.util.HashMap;
import java.util.Map;

/**
 * LeetCode 2404: Most Frequent Even Element
 * https://leetcode.com/problems/most-frequent-even-element/
 *
 * Time Complexity: O(N)
 * Space Complexity: O(N)
 */
public class MostFrequentEvenElement {
    public int mostFrequentEven(int[] nums) {
        Map<Integer, Integer> freq = new HashMap<>();
        int bestElement = -1;
        int bestCount = 0;

        for (int num : nums) {
            if (num % 2 != 0) {
                continue;
            }
            int count = freq.getOrDefault(num, 0) + 1;
            freq.put(num, count);

            if (count > bestCount || (count == bestCount && num < bestElement)) {
                bestCount = count;
                bestElement = num;
            }
        }
        return bestElement;
    }
}
