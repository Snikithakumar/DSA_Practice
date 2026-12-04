package HashMap;

import java.util.HashSet;
import java.util.Set;

/**
 * LeetCode 1832: Check if the Sentence Is Pangram
 * https://leetcode.com/problems/check-if-the-sentence-is-pangram/
 *
 * Time Complexity: O(N)
 * Space Complexity: O(1) auxiliary space (at most 26 unique letters)
 */
public class CheckIfTheSentenceIsPangram {
    public boolean checkIfPangram(String sentence) {
        Set<Character> letters = new HashSet<>();
        for (int i = 0; i < sentence.length(); i++) {
            letters.add(sentence.charAt(i));
            if (letters.size() == 26) {
                return true;
            }
        }
        return false;
    }
}
