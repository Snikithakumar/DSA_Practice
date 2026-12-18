package Stack;

/**
 * LeetCode 1717: Maximum Score From Removing Substrings
 * https://leetcode.com/problems/maximum-score-from-removing-substrings/
 *
 * Time Complexity: O(N)
 * Space Complexity: O(N)
 */
public class MaximumScoreFromRemovingSubstrings {
    public int maximumGain(String s, int x, int y) {
        char first = x >= y ? 'a' : 'b';
        char second = x >= y ? 'b' : 'a';
        int highScore = Math.max(x, y);
        int lowScore = Math.min(x, y);

        int totalScore = 0;
        StringBuilder afterFirstPass = new StringBuilder();
        totalScore += removePairs(s, first, second, highScore, afterFirstPass);

        StringBuilder afterSecondPass = new StringBuilder();
        totalScore += removePairs(afterFirstPass.toString(), second, first, lowScore, afterSecondPass);

        return totalScore;
    }

    private int removePairs(String s, char first, char second, int points, StringBuilder stack) {
        int score = 0;
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (c == second && stack.length() > 0 && stack.charAt(stack.length() - 1) == first) {
                stack.deleteCharAt(stack.length() - 1);
                score += points;
            } else {
                stack.append(c);
            }
        }
        return score;
    }
}
