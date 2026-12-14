package Stack;

/**
 * LeetCode 1541: Minimum Insertions to Balance a Parentheses String
 * https://leetcode.com/problems/minimum-insertions-to-balance-a-parentheses-string/
 *
 * Time Complexity: O(N)
 * Space Complexity: O(1)
 */
public class MinimumInsertionsToBalanceAParenthesesString {
    public int minInsertions(String s) {
        int insertions = 0;
        int rightNeeded = 0;

        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (c == '(') {
                if (rightNeeded % 2 == 1) {
                    insertions++;
                    rightNeeded--;
                }
                rightNeeded += 2;
            } else {
                rightNeeded--;
                if (rightNeeded == -1) {
                    insertions++;
                    rightNeeded = 1;
                }
            }
        }
        return insertions + rightNeeded;
    }
}
