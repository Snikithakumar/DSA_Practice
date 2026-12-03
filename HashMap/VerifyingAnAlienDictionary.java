package HashMap;

/**
 * LeetCode 953: Verifying an Alien Dictionary
 * https://leetcode.com/problems/verifying-an-alien-dictionary/
 *
 * Time Complexity: O(C) where C is the total content length of words
 * Space Complexity: O(1) auxiliary space (26-letter rank map)
 */
public class VerifyingAnAlienDictionary {
    public boolean isAlienSorted(String[] words, String order) {
        int[] rank = new int[26];
        for (int i = 0; i < order.length(); i++) {
            rank[order.charAt(i) - 'a'] = i;
        }

        for (int i = 0; i < words.length - 1; i++) {
            if (!inOrder(words[i], words[i + 1], rank)) {
                return false;
            }
        }
        return true;
    }

    private boolean inOrder(String w1, String w2, int[] rank) {
        int len = Math.min(w1.length(), w2.length());
        for (int i = 0; i < len; i++) {
            char c1 = w1.charAt(i);
            char c2 = w2.charAt(i);
            if (c1 != c2) {
                return rank[c1 - 'a'] < rank[c2 - 'a'];
            }
        }
        return w1.length() <= w2.length();
    }
}
