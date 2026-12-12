package Stack;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.List;

/**
 * LeetCode 636: Exclusive Time of Functions
 * https://leetcode.com/problems/exclusive-time-of-functions/
 *
 * Time Complexity: O(L) where L is the number of logs
 * Space Complexity: O(N) for call stack depth
 */
public class ExclusiveTimeOfFunctions {
    public int[] exclusiveTime(int n, List<String> logs) {
        int[] result = new int[n];
        Deque<Integer> stack = new ArrayDeque<>();
        int prevTime = 0;

        for (String log : logs) {
            String[] parts = log.split(":");
            int funcId = Integer.parseInt(parts[0]);
            boolean isStart = parts[1].equals("start");
            int timestamp = Integer.parseInt(parts[2]);

            if (isStart) {
                if (!stack.isEmpty()) {
                    result[stack.peek()] += timestamp - prevTime;
                }
                stack.push(funcId);
                prevTime = timestamp;
            } else {
                result[stack.pop()] += timestamp - prevTime + 1;
                prevTime = timestamp + 1;
            }
        }
        return result;
    }
}
