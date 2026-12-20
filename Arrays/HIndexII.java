package Arrays;

/**
 * LeetCode 275: H-Index II
 * https://leetcode.com/problems/h-index-ii/
 *
 * Time Complexity: O(log N)
 * Space Complexity: O(1)
 */
public class HIndexII {
    public int hIndex(int[] citations) {
        int n = citations.length;
        int left = 0;
        int right = n - 1;

        while (left <= right) {
            int mid = left + (right - left) / 2;
            if (citations[mid] >= n - mid) {
                right = mid - 1;
            } else {
                left = mid + 1;
            }
        }
        return n - left;
    }
}
