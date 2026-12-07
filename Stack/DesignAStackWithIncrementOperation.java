package Stack;

/**
 * LeetCode 1381: Design a Stack With Increment Operation
 * https://leetcode.com/problems/design-a-stack-with-increment-operation/
 *
 * Time Complexity: O(1) per push, pop, and increment operation (lazy propagation)
 * Space Complexity: O(maxSize)
 */
public class DesignAStackWithIncrementOperation {
    private final int[] stack;
    private final int[] inc;
    private int top;

    public DesignAStackWithIncrementOperation(int maxSize) {
        stack = new int[maxSize];
        inc = new int[maxSize];
        top = -1;
    }

    public void push(int x) {
        if (top + 1 < stack.length) {
            stack[++top] = x;
        }
    }

    public int pop() {
        if (top < 0) {
            return -1;
        }
        int result = stack[top] + inc[top];
        if (top > 0) {
            inc[top - 1] += inc[top];
        }
        inc[top] = 0;
        top--;
        return result;
    }

    public void increment(int k, int val) {
        if (top >= 0) {
            int idx = Math.min(k - 1, top);
            inc[idx] += val;
        }
    }
}
