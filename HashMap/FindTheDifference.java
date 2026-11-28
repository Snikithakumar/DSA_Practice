package HashMap;

import java.util.HashMap;
import java.util.Map;

/**
 * LeetCode 389: Find the Difference
 * https://leetcode.com/problems/find-the-difference/
 *
 * Time Complexity: O(N)
 * Space Complexity: O(1) auxiliary
 */
public class FindTheDifference {
    public char findTheDifference(String s, String t) {
        int charCode = 0;
        for (int i = 0; i < t.length(); i++) {
            charCode += t.charAt(i);
        }
        for (int i = 0; i < s.length(); i++) {
            charCode -= s.charAt(i);
        }
        return (char) charCode;
    }
}
