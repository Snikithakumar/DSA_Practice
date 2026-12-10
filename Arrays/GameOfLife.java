package Arrays;

/**
 * LeetCode 289: Game of Life
 * https://leetcode.com/problems/game-of-life/
 *
 * Time Complexity: O(M * N)
 * Space Complexity: O(1)
 */
public class GameOfLife {
    public void gameOfLife(int[][] board) {
        int rows = board.length;
        int cols = board[0].length;
        int[] dirs = {-1, 0, 1};

        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                int liveNeighbors = 0;
                for (int dr : dirs) {
                    for (int dc : dirs) {
                        if (dr == 0 && dc == 0) continue;
                        int nr = r + dr;
                        int nc = c + dc;
                        if (nr >= 0 && nr < rows && nc >= 0 && nc < cols && (board[nr][nc] & 1) == 1) {
                            liveNeighbors++;
                        }
                    }
                }

                int current = board[r][c] & 1;
                if (current == 1 && (liveNeighbors == 2 || liveNeighbors == 3)) {
                    board[r][c] |= 2;
                } else if (current == 0 && liveNeighbors == 3) {
                    board[r][c] |= 2;
                }
            }
        }

        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                board[r][c] >>= 1;
            }
        }
    }
}
