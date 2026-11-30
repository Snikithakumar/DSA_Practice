package HashMap;

import java.util.HashSet;
import java.util.Set;

/**
 * LeetCode 771: Jewels and Stones
 * https://leetcode.com/problems/jewels-and-stones/
 *
 * Time Complexity: O(J + S) where J is jewels.length and S is stones.length
 * Space Complexity: O(J)
 */
public class JewelsAndStones {
    public int numJewelsInStones(String jewels, String stones) {
        Set<Character> jewelSet = new HashSet<>();
        for (int i = 0; i < jewels.length(); i++) {
            jewelSet.add(jewels.charAt(i));
        }

        int count = 0;
        for (int i = 0; i < stones.length(); i++) {
            if (jewelSet.contains(stones.charAt(i))) {
                count++;
            }
        }
        return count;
    }
}
