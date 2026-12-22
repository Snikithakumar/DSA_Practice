package Stack;

import java.util.ArrayDeque;
import java.util.Deque;

/**
 * LeetCode 2434: Using a Robot to Print the Lexicographically Smallest String
 * https://leetcode.com/problems/using-a-robot-to-print-the-lexicographically-smallest-string/
 *
 * Time Complexity: O(N)
 * Space Complexity: O(N)
 */
public class UsingARobotToPrintTheLexicographicallySmallestString {
    public String robotWithString(String s) {
        int[] freq = new int[26];
        for (int i = 0; i < s.length(); i++) {
            freq[s.charAt(i) - 'a']++;
        }

        Deque<Character> stack = new ArrayDeque<>();
        StringBuilder paper = new StringBuilder(s.length());
        int minChar = 0;

        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            stack.push(c);
            freq[c - 'a']--;

            while (minChar < 26 && freq[minChar] == 0) {
                minChar++;
            }
            while (!stack.isEmpty() && (stack.peek() - 'a') <= minChar) {
                paper.append(stack.pop());
            }
        }

        while (!stack.isEmpty()) {
            paper.append(stack.pop());
        }
        return paper.toString();
    }
}
