package Stack;

import java.util.LinkedList;
import java.util.Queue;

/**
 * LeetCode 225: Implement Stack using Queues
 * https://leetcode.com/problems/implement-stack-using-queues/
 *
 * Time Complexity: O(N) for push, O(1) for pop, top, empty
 * Space Complexity: O(N)
 */
public class ImplementStackUsingQueues {
    private final Queue<Integer> queue;

    public ImplementStackUsingQueues() {
        queue = new LinkedList<>();
    }

    public void push(int x) {
        int size = queue.size();
        queue.offer(x);
        for (int i = 0; i < size; i++) {
            queue.offer(queue.poll());
        }
    }

    public int pop() {
        return queue.poll();
    }

    public int top() {
        return queue.peek();
    }

    public boolean empty() {
        return queue.isEmpty();
    }
}
