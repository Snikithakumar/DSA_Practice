package Stack;

import java.util.ArrayDeque;
import java.util.Deque;

/**
 * LeetCode 1472: Design Browser History
 * https://leetcode.com/problems/design-browser-history/
 *
 * Time Complexity: O(1) for visit, O(steps) for back and forward
 * Space Complexity: O(N) where N is total visited URLs
 */
public class DesignBrowserHistory {
    private final Deque<String> backStack;
    private final Deque<String> forwardStack;

    public DesignBrowserHistory(String homepage) {
        backStack = new ArrayDeque<>();
        forwardStack = new ArrayDeque<>();
        backStack.push(homepage);
    }

    public void visit(String url) {
        backStack.push(url);
        forwardStack.clear();
    }

    public String back(int steps) {
        while (steps > 0 && backStack.size() > 1) {
            forwardStack.push(backStack.pop());
            steps--;
        }
        return backStack.peek();
    }

    public String forward(int steps) {
        while (steps > 0 && !forwardStack.isEmpty()) {
            backStack.push(forwardStack.pop());
            steps--;
        }
        return backStack.peek();
    }
}
