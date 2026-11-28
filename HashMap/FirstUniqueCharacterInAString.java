package HashMap;

import java.util.HashMap;
import java.util.Map;

/**
 * LeetCode 387: First Unique Character in a String
 * https://leetcode.com/problems/first-unique-character-in-a-string/
 *
 * Time Complexity: O(N)
 * Space Complexity: O(1) auxiliary (bounded by 26 characters)
 */
public class FirstUniqueCharacterInAString {
    public int firstUniqChar(String s) {
        int[] freq = new int[26];
        for (int i = 0; i < s.length(); i++) {
            freq[s.charAt(i) - 'a']++;
        }
        for (int i = 0; i < s.length(); i++) {
            if (freq[s.charAt(i) - 'a'] == 1) {
                return i;
            }
        }
        return -1;
    }
}
