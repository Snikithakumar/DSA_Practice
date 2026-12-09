package Arrays;

/**
 * LeetCode 59: Spiral Matrix II
 * https://leetcode.com/problems/spiral-matrix-ii/
 *
 * Time Complexity: O(N^2)
 * Space Complexity: O(1) auxiliary space (excluding output matrix)
 */
public class SpiralMatrixII {
    public int[][] generateMatrix(int n) {
        int[][] matrix = new int[n][n];
        int top = 0;
        int bottom = n - 1;
        int left = 0;
        int right = n - 1;
        int val = 1;

        while (top <= bottom && left <= right) {
            for (int c = left; c <= right; c++) {
                matrix[top][c] = val++;
            }
            top++;

            for (int r = top; r <= bottom; r++) {
                matrix[r][right] = val++;
            }
            right--;

            if (top <= bottom) {
                for (int c = right; c >= left; c--) {
                    matrix[bottom][c] = val++;
                }
                bottom--;
            }

            if (left <= right) {
                for (int r = bottom; r >= top; r--) {
                    matrix[r][left] = val++;
                }
                left++;
            }
        }
        return matrix;
    }
}
