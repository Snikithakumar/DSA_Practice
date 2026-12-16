package Stack;

/**
 * LeetCode 1003: Check If Word Is Valid After Substitutions
 * https://leetcode.com/problems/check-if-word-is-valid-after-substitutions/
 *
 * Time Complexity: O(N)
 * Space Complexity: O(N)
 */
public class CheckIfWordIsValidAfterSubstitutions {
    public boolean isValid(String s) {
        char[] stack = new char[s.length()];
        int top = 0;

        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (c == 'c') {
                if (top < 2 || stack[--top] != 'b' || stack[--top] != 'a') {
                    return false;
                }
            } else {
                stack[top++] = c;
            }
        }
        return top == 0;
    }
}
