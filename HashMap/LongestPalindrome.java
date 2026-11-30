package HashMap;

import java.util.HashSet;
import java.util.Set;

/**
 * LeetCode 409: Longest Palindrome
 * https://leetcode.com/problems/longest-palindrome/
 *
 * Time Complexity: O(N) where N is s.length()
 * Space Complexity: O(1) auxiliary space (bounded character set)
 */
public class LongestPalindrome {
    public int longestPalindrome(String s) {
        Set<Character> unmatched = new HashSet<>();
        int length = 0;

        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (unmatched.remove(c)) {
                length += 2;
            } else {
                unmatched.add(c);
            }
        }

        if (!unmatched.isEmpty()) {
            length += 1;
        }
        return length;
    }
}
