package Arrays;

/**
 * LeetCode 769: Max Chunks To Make Sorted
 * https://leetcode.com/problems/max-chunks-to-make-sorted/
 *
 * Time Complexity: O(N)
 * Space Complexity: O(1)
 */
public class MaxChunksToMakeSorted {
    public int maxChunksToSorted(int[] arr) {
        int maxSoFar = 0;
        int chunks = 0;

        for (int i = 0; i < arr.length; i++) {
            maxSoFar = Math.max(maxSoFar, arr[i]);
            if (maxSoFar == i) {
                chunks++;
            }
        }
        return chunks;
    }
}
