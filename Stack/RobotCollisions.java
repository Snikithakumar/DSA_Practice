package Stack;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Deque;
import java.util.List;

/**
 * LeetCode 2751: Robot Collisions
 * https://leetcode.com/problems/robot-collisions/
 *
 * Time Complexity: O(N log N) due to sorting positions
 * Space Complexity: O(N)
 */
public class RobotCollisions {
    public List<Integer> survivedRobotsHealths(int[] positions, int[] healths, String directions) {
        int n = positions.length;
        Integer[] order = new Integer[n];
        for (int i = 0; i < n; i++) {
            order[i] = i;
        }
        Arrays.sort(order, (a, b) -> Integer.compare(positions[a], positions[b]));

        Deque<Integer> stack = new ArrayDeque<>();
        for (int idx : order) {
            if (directions.charAt(idx) == 'R') {
                stack.push(idx);
            } else {
                while (!stack.isEmpty() && healths[idx] > 0) {
                    int topIdx = stack.peek();
                    if (healths[topIdx] < healths[idx]) {
                        healths[topIdx] = 0;
                        stack.pop();
                        healths[idx]--;
                    } else if (healths[topIdx] > healths[idx]) {
                        healths[topIdx]--;
                        healths[idx] = 0;
                    } else {
                        healths[topIdx] = 0;
                        stack.pop();
                        healths[idx] = 0;
                    }
                }
            }
        }

        List<Integer> survivors = new ArrayList<>();
        for (int h : healths) {
            if (h > 0) {
                survivors.add(h);
            }
        }
        return survivors;
    }
}
