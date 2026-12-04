package HashMap;

import java.util.HashSet;
import java.util.Set;

/**
 * LeetCode 1496: Path Crossing
 * https://leetcode.com/problems/path-crossing/
 *
 * Time Complexity: O(N)
 * Space Complexity: O(N)
 */
public class PathCrossing {
    public boolean isPathCrossing(String path) {
        Set<String> visited = new HashSet<>();
        int x = 0;
        int y = 0;
        visited.add("0,0");

        for (int i = 0; i < path.length(); i++) {
            char dir = path.charAt(i);
            if (dir == 'N') {
                y++;
            } else if (dir == 'S') {
                y--;
            } else if (dir == 'E') {
                x++;
            } else if (dir == 'W') {
                x--;
            }

            String coord = x + "," + y;
            if (!visited.add(coord)) {
                return true;
            }
        }
        return false;
    }
}
