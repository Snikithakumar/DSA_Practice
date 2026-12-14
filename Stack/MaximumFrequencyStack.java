package Stack;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.HashMap;
import java.util.Map;

/**
 * LeetCode 895: Maximum Frequency Stack
 * https://leetcode.com/problems/maximum-frequency-stack/
 *
 * Time Complexity: O(1) for both push and pop
 * Space Complexity: O(N)
 */
public class MaximumFrequencyStack {
    private final Map<Integer, Integer> freq;
    private final Map<Integer, Deque<Integer>> group;
    private int maxFreq;

    public MaximumFrequencyStack() {
        freq = new HashMap<>();
        group = new HashMap<>();
        maxFreq = 0;
    }

    public void push(int val) {
        int f = freq.getOrDefault(val, 0) + 1;
        freq.put(val, f);
        if (f > maxFreq) {
            maxFreq = f;
        }
        group.computeIfAbsent(f, k -> new ArrayDeque<>()).push(val);
    }

    public int pop() {
        Deque<Integer> stack = group.get(maxFreq);
        int val = stack.pop();
        freq.put(val, maxFreq - 1);
        if (stack.isEmpty()) {
            maxFreq--;
        }
        return val;
    }
}
