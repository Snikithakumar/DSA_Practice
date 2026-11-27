package HashMap;

import java.util.HashMap;
import java.util.Map;

/**
 * LeetCode 383: Ransom Note
 * https://leetcode.com/problems/ransom-note/
 *
 * Time Complexity: O(M + N) where M is length of ransomNote and N is length of magazine
 * Space Complexity: O(1) auxiliary space (26 lowercase English letters)
 */
public class RansomNote {
    public boolean canConstruct(String ransomNote, String magazine) {
        int[] counts = new int[26];
        for (int i = 0; i < magazine.length(); i++) {
            counts[magazine.charAt(i) - 'a']++;
        }

        for (int i = 0; i < ransomNote.length(); i++) {
            int idx = ransomNote.charAt(i) - 'a';
            counts[idx]--;
            if (counts[idx] < 0) {
                return false;
            }
        }

        return true;
    }
}
