package HashMap;

import java.util.HashMap;
import java.util.Map;

/**
 * LeetCode 349: Intersection of Two Arrays
 * https://leetcode.com/problems/intersection-of-two-arrays/
 *
 * Time Complexity: O(M + N)
 * Space Complexity: O(M + N)
 */
public class IntersectionOfTwoArrays {
    public int[] intersection(int[] nums1, int[] nums2) {
        java.util.Set<Integer> set1 = new java.util.HashSet<>();
        for (int n : nums1) {
            set1.add(n);
        }

        java.util.Set<Integer> resultSet = new java.util.HashSet<>();
        for (int n : nums2) {
            if (set1.contains(n)) {
                resultSet.add(n);
            }
        }

        int[] result = new int[resultSet.size()];
        int idx = 0;
        for (int n : resultSet) {
            result[idx++] = n;
        }
        return result;
    }
}
