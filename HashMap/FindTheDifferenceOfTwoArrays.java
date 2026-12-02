package HashMap;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * LeetCode 2215: Find the Difference of Two Arrays
 * https://leetcode.com/problems/find-the-difference-of-two-arrays/
 *
 * Time Complexity: O(M + N) where M and N are lengths of nums1 and nums2
 * Space Complexity: O(M + N)
 */
public class FindTheDifferenceOfTwoArrays {
    public List<List<Integer>> findDifference(int[] nums1, int[] nums2) {
        Set<Integer> set1 = new HashSet<>();
        for (int n : nums1) {
            set1.add(n);
        }

        Set<Integer> set2 = new HashSet<>();
        for (int n : nums2) {
            set2.add(n);
        }

        List<Integer> onlyIn1 = new ArrayList<>();
        for (int n : set1) {
            if (!set2.contains(n)) {
                onlyIn1.add(n);
            }
        }

        List<Integer> onlyIn2 = new ArrayList<>();
        for (int n : set2) {
            if (!set1.contains(n)) {
                onlyIn2.add(n);
            }
        }

        return Arrays.asList(onlyIn1, onlyIn2);
    }
}
