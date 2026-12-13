package Arrays;

import java.util.ArrayList;
import java.util.List;

/**
 * LeetCode 118: Pascal's Triangle
 * https://leetcode.com/problems/pascals-triangle/
 *
 * Time Complexity: O(numRows^2)
 * Space Complexity: O(1) auxiliary space (excluding output list)
 */
public class PascalsTriangle {
    public List<List<Integer>> generate(int numRows) {
        List<List<Integer>> triangle = new ArrayList<>(numRows);
        for (int r = 0; r < numRows; r++) {
            List<Integer> row = new ArrayList<>(r + 1);
            for (int c = 0; c <= r; c++) {
                if (c == 0 || c == r) {
                    row.add(1);
                } else {
                    List<Integer> prevRow = triangle.get(r - 1);
                    row.add(prevRow.get(c - 1) + prevRow.get(c));
                }
            }
            triangle.add(row);
        }
        return triangle;
    }
}
