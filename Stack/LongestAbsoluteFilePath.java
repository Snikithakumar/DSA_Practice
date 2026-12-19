package Stack;

import java.util.ArrayDeque;
import java.util.Deque;

/**
 * LeetCode 388: Longest Absolute File Path
 * https://leetcode.com/problems/longest-absolute-file-path/
 *
 * Time Complexity: O(N)
 * Space Complexity: O(N)
 */
public class LongestAbsoluteFilePath {
    public int lengthLongestPath(String input) {
        Deque<Integer> stack = new ArrayDeque<>();
        stack.push(0);
        int maxLen = 0;

        for (String line : input.split("\n")) {
            int depth = 0;
            while (depth < line.length() && line.charAt(depth) == '\t') {
                depth++;
            }

            while (stack.size() > depth + 1) {
                stack.pop();
            }

            int nameLen = line.length() - depth;
            if (line.indexOf('.') != -1) {
                maxLen = Math.max(maxLen, stack.peek() + nameLen);
            } else {
                stack.push(stack.peek() + nameLen + 1);
            }
        }
        return maxLen;
    }
}
