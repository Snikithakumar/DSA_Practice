package Stack;

import java.util.ArrayDeque;
import java.util.Deque;

/**
 * LeetCode 1944: Number of Visible People in a Queue
 * https://leetcode.com/problems/number-of-visible-people-in-a-queue/
 *
 * Time Complexity: O(N)
 * Space Complexity: O(N)
 */
public class NumberOfVisiblePeopleInAQueue {
    public int[] canSeePersonsCount(int[] heights) {
        int n = heights.length;
        int[] visibleCount = new int[n];
        Deque<Integer> stack = new ArrayDeque<>();

        for (int i = n - 1; i >= 0; i--) {
            int count = 0;
            while (!stack.isEmpty() && heights[i] > stack.peek()) {
                stack.pop();
                count++;
            }
            if (!stack.isEmpty()) {
                count++;
            }
            visibleCount[i] = count;
            stack.push(heights[i]);
        }
        return visibleCount;
    }
}
