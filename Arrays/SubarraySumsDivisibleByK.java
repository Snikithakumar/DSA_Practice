package Arrays;

/**
 * LeetCode 974: Subarray Sums Divisible by K
 * https://leetcode.com/problems/subarray-sums-divisible-by-k/
 *
 * Time Complexity: O(N)
 * Space Complexity: O(K)
 */
public class SubarraySumsDivisibleByK {
    public int subarraysDivByK(int[] nums, int k) {
        int[] modCount = new int[k];
        modCount[0] = 1;

        int prefixMod = 0;
        int count = 0;

        for (int num : nums) {
            prefixMod = ((prefixMod + num % k) + k) % k;
            count += modCount[prefixMod];
            modCount[prefixMod]++;
        }
        return count;
    }
}
