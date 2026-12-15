package Stack;

import java.util.ArrayDeque;
import java.util.Deque;

/**
 * LeetCode 768: Max Chunks To Make Sorted II
 * https://leetcode.com/problems/max-chunks-to-make-sorted-ii/
 *
 * Time Complexity: O(N)
 * Space Complexity: O(N)
 */
public class MaxChunksToMakeSortedII {
    public int maxChunksToSorted(int[] arr) {
        Deque<Integer> stack = new ArrayDeque<>();
        for (int num : arr) {
            if (stack.isEmpty() || num >= stack.peek()) {
                stack.push(num);
            } else {
                int chunkMax = stack.pop();
                while (!stack.isEmpty() && stack.peek() > num) {
                    stack.pop();
                }
                stack.push(chunkMax);
            }
        }
        return stack.size();
    }
}
