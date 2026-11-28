package HashMap;

import java.util.HashMap;
import java.util.Map;

/**
 * LeetCode 1207: Unique Number of Occurrences
 * https://leetcode.com/problems/unique-number-of-occurrences/
 *
 * Time Complexity: O(N)
 * Space Complexity: O(N)
 */
public class UniqueNumberOfOccurrences {
    public boolean uniqueOccurrences(int[] arr) {
        Map<Integer, Integer> freqMap = new HashMap<>();
        for (int num : arr) {
            freqMap.put(num, freqMap.getOrDefault(num, 0) + 1);
        }

        java.util.Set<Integer> uniqueFreqs = new java.util.HashSet<>(freqMap.values());
        return uniqueFreqs.size() == freqMap.size();
    }
}
