package Stack;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.HashMap;
import java.util.Map;
import java.util.TreeMap;

/**
 * LeetCode 726: Number of Atoms
 * https://leetcode.com/problems/number-of-atoms/
 *
 * Time Complexity: O(N^2) worst case due to nested merges, or O(N log K) for sorting K unique atoms
 * Space Complexity: O(N)
 */
public class NumberOfAtoms {
    public String countOfAtoms(String formula) {
        int n = formula.length();
        Deque<Map<String, Integer>> stack = new ArrayDeque<>();
        stack.push(new HashMap<>());

        int i = 0;
        while (i < n) {
            char c = formula.charAt(i);
            if (c == '(') {
                stack.push(new HashMap<>());
                i++;
            } else if (c == ')') {
                i++;
                int start = i;
                while (i < n && Character.isDigit(formula.charAt(i))) {
                    i++;
                }
                int mult = (start < i) ? Integer.parseInt(formula.substring(start, i)) : 1;

                Map<String, Integer> inner = stack.pop();
                Map<String, Integer> parent = stack.peek();
                for (Map.Entry<String, Integer> entry : inner.entrySet()) {
                    parent.put(entry.getKey(), parent.getOrDefault(entry.getKey(), 0) + entry.getValue() * mult);
                }
            } else {
                int start = i++;
                while (i < n && Character.isLowerCase(formula.charAt(i))) {
                    i++;
                }
                String atom = formula.substring(start, i);

                int countStart = i;
                while (i < n && Character.isDigit(formula.charAt(i))) {
                    i++;
                }
                int count = (countStart < i) ? Integer.parseInt(formula.substring(countStart, i)) : 1;

                Map<String, Integer> curr = stack.peek();
                curr.put(atom, curr.getOrDefault(atom, 0) + count);
            }
        }

        TreeMap<String, Integer> sorted = new TreeMap<>(stack.pop());
        StringBuilder sb = new StringBuilder();
        for (Map.Entry<String, Integer> entry : sorted.entrySet()) {
            sb.append(entry.getKey());
            if (entry.getValue() > 1) {
                sb.append(entry.getValue());
            }
        }
        return sb.toString();
    }
}
