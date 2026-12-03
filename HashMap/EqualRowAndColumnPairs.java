package HashMap;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * LeetCode 2352: Equal Row and Column Pairs
 * https://leetcode.com/problems/equal-row-and-column-pairs/
 *
 * Time Complexity: O(N^2)
 * Space Complexity: O(N^2)
 */
public class EqualRowAndColumnPairs {
    public int equalPairs(int[][] grid) {
        int n = grid.length;
        Map<List<Integer>, Integer> rowFreq = new HashMap<>();

        for (int r = 0; r < n; r++) {
            Integer[] row = new Integer[n];
            for (int c = 0; c < n; c++) {
                row[c] = grid[r][c];
            }
            List<Integer> rowKey = Arrays.asList(row);
            rowFreq.put(rowKey, rowFreq.getOrDefault(rowKey, 0) + 1);
        }

        int pairs = 0;
        for (int c = 0; c < n; c++) {
            Integer[] col = new Integer[n];
            for (int r = 0; r < n; r++) {
                col[r] = grid[r][c];
            }
            pairs += rowFreq.getOrDefault(Arrays.asList(col), 0);
        }

        return pairs;
    }
}
