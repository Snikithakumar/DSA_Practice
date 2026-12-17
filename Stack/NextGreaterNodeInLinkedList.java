package Stack;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;

/**
 * LeetCode 1019: Next Greater Node In Linked List
 * https://leetcode.com/problems/next-greater-node-in-linked-list/
 *
 * Time Complexity: O(N)
 * Space Complexity: O(N)
 */
public class NextGreaterNodeInLinkedList {
    public static class ListNode {
        public int val;
        public ListNode next;
        public ListNode() {}
        public ListNode(int val) { this.val = val; }
        public ListNode(int val, ListNode next) {
            this.val = val;
            this.next = next;
        }
    }

    public int[] nextLargerNodes(ListNode head) {
        List<Integer> values = new ArrayList<>();
        for (ListNode curr = head; curr != null; curr = curr.next) {
            values.add(curr.val);
        }

        int n = values.size();
        int[] result = new int[n];
        Deque<Integer> stack = new ArrayDeque<>();

        for (int i = 0; i < n; i++) {
            int val = values.get(i);
            while (!stack.isEmpty() && values.get(stack.peek()) < val) {
                result[stack.pop()] = val;
            }
            stack.push(i);
        }
        return result;
    }
}
