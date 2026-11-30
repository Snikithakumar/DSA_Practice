package HashMap;

/**
 * LeetCode 1189: Maximum Number of Balloons
 * https://leetcode.com/problems/maximum-number-of-balloons/
 *
 * Time Complexity: O(N) where N is text.length()
 * Space Complexity: O(1) auxiliary space (fixed 26-letter frequency table)
 */
public class MaximumNumberOfBalloons {
    public int maxNumberOfBalloons(String text) {
        int[] freq = new int[26];
        for (int i = 0; i < text.length(); i++) {
            freq[text.charAt(i) - 'a']++;
        }

        int b = freq['b' - 'a'];
        int a = freq['a' - 'a'];
        int l = freq['l' - 'a'] / 2;
        int o = freq['o' - 'a'] / 2;
        int n = freq['n' - 'a'];

        return Math.min(b, Math.min(a, Math.min(l, Math.min(o, n))));
    }
}
