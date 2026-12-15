package Stack;

import java.util.ArrayDeque;
import java.util.Deque;

/**
 * LeetCode 1106: Parsing A Boolean Expression
 * https://leetcode.com/problems/parsing-a-boolean-expression/
 *
 * Time Complexity: O(N)
 * Space Complexity: O(N)
 */
public class ParsingABooleanExpression {
    public boolean parseBoolExpr(String expression) {
        Deque<Character> stack = new ArrayDeque<>();
        for (int i = 0; i < expression.length(); i++) {
            char c = expression.charAt(i);
            if (c == ',') {
                continue;
            }
            if (c == ')') {
                boolean hasTrue = false;
                boolean hasFalse = false;
                while (stack.peek() != '(') {
                    char val = stack.pop();
                    if (val == 't') {
                        hasTrue = true;
                    } else {
                        hasFalse = true;
                    }
                }
                stack.pop(); // discard '('
                char op = stack.pop();
                if (op == '!') {
                    stack.push(hasTrue ? 'f' : 't');
                } else if (op == '&') {
                    stack.push(hasFalse ? 'f' : 't');
                } else { // '|'
                    stack.push(hasTrue ? 't' : 'f');
                }
            } else {
                stack.push(c);
            }
        }
        return stack.peek() == 't';
    }
}
