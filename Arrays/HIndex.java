package Arrays;

/**
 * LeetCode 274: H-Index
 * https://leetcode.com/problems/h-index/
 *
 * Time Complexity: O(N)
 * Space Complexity: O(N)
 */
public class HIndex {
    public int hIndex(int[] citations) {
        int n = citations.length;
        int[] buckets = new int[n + 1];

        for (int c : citations) {
            buckets[Math.min(c, n)]++;
        }

        int papers = 0;
        for (int h = n; h >= 0; h--) {
            papers += buckets[h];
            if (papers >= h) {
                return h;
            }
        }
        return 0;
    }
}
