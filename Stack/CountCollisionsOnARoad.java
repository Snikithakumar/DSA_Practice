package Stack;

import java.util.ArrayDeque;
import java.util.Deque;

/**
 * LeetCode 2211: Count Collisions on a Road
 * https://leetcode.com/problems/count-collisions-on-a-road/
 *
 * Time Complexity: O(N)
 * Space Complexity: O(N)
 */
public class CountCollisionsOnARoad {
    public int countCollisions(String directions) {
        Deque<Character> stack = new ArrayDeque<>();
        int collisions = 0;

        for (int i = 0; i < directions.length(); i++) {
            char dir = directions.charAt(i);
            if (dir == 'R') {
                stack.push('R');
            } else if (dir == 'S') {
                while (!stack.isEmpty() && stack.peek() == 'R') {
                    stack.pop();
                    collisions += 1;
                }
                stack.push('S');
            } else { // dir == 'L'
                if (!stack.isEmpty() && stack.peek() == 'R') {
                    stack.pop();
                    collisions += 2;
                    while (!stack.isEmpty() && stack.peek() == 'R') {
                        stack.pop();
                        collisions += 1;
                    }
                    stack.push('S');
                } else if (!stack.isEmpty() && stack.peek() == 'S') {
                    collisions += 1;
                }
            }
        }
        return collisions;
    }
}
