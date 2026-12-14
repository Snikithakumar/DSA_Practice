package Arrays;

import java.util.ArrayList;
import java.util.List;

/**
 * LeetCode 119: Pascal's Triangle II
 * https://leetcode.com/problems/pascals-triangle-ii/
 *
 * Time Complexity: O(rowIndex^2)
 * Space Complexity: O(rowIndex)
 */
public class PascalsTriangleII {
    public List<Integer> getRow(int rowIndex) {
        List<Integer> row = new ArrayList<>(rowIndex + 1);
        row.add(1);
        for (int i = 1; i <= rowIndex; i++) {
            for (int j = i - 1; j >= 1; j--) {
                row.set(j, row.get(j) + row.get(j - 1));
            }
            row.add(1);
        }
        return row;
    }
}
