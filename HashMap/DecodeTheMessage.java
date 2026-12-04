package HashMap;

import java.util.HashMap;
import java.util.Map;

/**
 * LeetCode 2325: Decode the Message
 * https://leetcode.com/problems/decode-the-message/
 *
 * Time Complexity: O(K + M) where K is key.length() and M is message.length()
 * Space Complexity: O(1) auxiliary space (26 letter substitution map)
 */
public class DecodeTheMessage {
    public String decodeMessage(String key, String message) {
        Map<Character, Character> cipher = new HashMap<>();
        char nextChar = 'a';

        for (int i = 0; i < key.length(); i++) {
            char c = key.charAt(i);
            if (c != ' ' && !cipher.containsKey(c)) {
                cipher.put(c, nextChar++);
            }
        }

        StringBuilder decoded = new StringBuilder(message.length());
        for (int i = 0; i < message.length(); i++) {
            char c = message.charAt(i);
            decoded.append(c == ' ' ? ' ' : cipher.get(c));
        }
        return decoded.toString();
    }
}
