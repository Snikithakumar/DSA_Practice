package HashMap;

import java.util.HashMap;
import java.util.Map;

/**
 * LeetCode 205: Isomorphic Strings
 * https://leetcode.com/problems/isomorphic-strings/
 *
 * Time Complexity: O(N)
 * Space Complexity: O(1) since character set is bounded (ASCII)
 */
public class IsomorphicStrings {
    public boolean isIsomorphic(String s, String t) {
        if (s.length() != t.length()) {
            return false;
        }

        int[] mapSToT = new int[256];
        int[] mapTToS = new int[256];

        for (int i = 0; i < s.length(); i++) {
            char charS = s.charAt(i);
            char charT = t.charAt(i);

            // Using 1-based index (i + 1) to distinguish from default 0
            if (mapSToT[charS] != mapTToS[charT]) {
                return false;
            }

            mapSToT[charS] = i + 1;
            mapTToS[charT] = i + 1;
        }

        return true;
    }
}
