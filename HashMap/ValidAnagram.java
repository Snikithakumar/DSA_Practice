package HashMap;

import java.util.HashMap;
import java.util.Map;

/**
 * LeetCode 242: Valid Anagram
 * https://leetcode.com/problems/valid-anagram/
 *
 * Time Complexity: O(N)
 * Space Complexity: O(1) auxiliary (26 characters)
 */
public class ValidAnagram {
    public boolean isAnagram(String s, String t) {
        if (s.length() != t.length()) {
            return false;
        }
        int[] counts = new int[26];
        for (int i = 0; i < s.length(); i++) {
            counts[s.charAt(i) - 'a']++;
            counts[t.charAt(i) - 'a']--;
        }
        for (int count : counts) {
            if (count != 0) {
                return false;
            }
        }
        return true;
    }
}
