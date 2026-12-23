package Stack;

import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Deque;

/**
 * LeetCode 1776: Car Fleet II
 * https://leetcode.com/problems/car-fleet-ii/
 *
 * Time Complexity: O(N)
 * Space Complexity: O(N)
 */
public class CarFleetII {
    public double[] getCollisionTimes(int[][] cars) {
        int n = cars.length;
        double[] answer = new double[n];
        Arrays.fill(answer, -1.0);
        Deque<Integer> stack = new ArrayDeque<>();

        for (int i = n - 1; i >= 0; i--) {
            int pos = cars[i][0];
            int speed = cars[i][1];

            while (!stack.isEmpty()) {
                int j = stack.peek();
                int nextPos = cars[j][0];
                int nextSpeed = cars[j][1];

                if (speed <= nextSpeed) {
                    stack.pop();
                    continue;
                }

                double collisionTime = (double) (nextPos - pos) / (speed - nextSpeed);
                if (answer[j] > 0 && collisionTime >= answer[j]) {
                    stack.pop();
                } else {
                    answer[i] = collisionTime;
                    break;
                }
            }
            stack.push(i);
        }
        return answer;
    }
}
