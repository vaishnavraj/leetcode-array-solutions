package leetcodearrays;

import java.util.*;

/**
 * ========================================================================
 *  LEETCODE ARRAY PROBLEMS — PATTERN 7: MATRIX
 * ========================================================================
 */
public class A07_Matrix {

    // ────────────────────────────────────────────────────────────────
    // 1. Set Matrix Zeroes (LC #73) | Medium
    // If an element is 0, set its entire row and column to 0.
    // ────────────────────────────────────────────────────────────────
    public void setZeroes(int[][] matrix) {
        int m = matrix.length, n = matrix[0].length;
        boolean firstRow = false, firstCol = false;
        for (int i = 0; i < m; i++)
            if (matrix[i][0] == 0) firstCol = true;
        for (int j = 0; j < n; j++)
            if (matrix[0][j] == 0) firstRow = true;
        for (int i = 1; i < m; i++)
            for (int j = 1; j < n; j++)
                if (matrix[i][j] == 0) {
                    matrix[i][0] = 0;
                    matrix[0][j] = 0;
                }
        for (int i = 1; i < m; i++)
            for (int j = 1; j < n; j++)
                if (matrix[i][0] == 0 || matrix[0][j] == 0)
                    matrix[i][j] = 0;
        if (firstRow) Arrays.fill(matrix[0], 0);
        if (firstCol) for (int i = 0; i < m; i++) matrix[i][0] = 0;
    }
    // Time: O(m*n) | Space: O(1)


    // ────────────────────────────────────────────────────────────────
    // 2. Spiral Matrix (LC #54) | Medium
    // Return all elements in spiral order.
    // ────────────────────────────────────────────────────────────────
    public List<Integer> spiralOrder(int[][] matrix) {
        List<Integer> result = new ArrayList<>();
        int top = 0, bottom = matrix.length - 1;
        int left = 0, right = matrix[0].length - 1;
        while (top <= bottom && left <= right) {
            for (int j = left; j <= right; j++) result.add(matrix[top][j]);
            top++;
            for (int i = top; i <= bottom; i++) result.add(matrix[i][right]);
            right--;
            if (top <= bottom) {
                for (int j = right; j >= left; j--) result.add(matrix[bottom][j]);
                bottom--;
            }
            if (left <= right) {
                for (int i = bottom; i >= top; i--) result.add(matrix[i][left]);
                left++;
            }
        }
        return result;
    }
    // Time: O(m*n) | Space: O(1) excluding output


    // ────────────────────────────────────────────────────────────────
    // 3. Spiral Matrix II (LC #59) | Medium
    // Generate n×n matrix filled with 1 to n² in spiral order.
    // ────────────────────────────────────────────────────────────────
    public int[][] generateMatrix(int n) {
        int[][] matrix = new int[n][n];
        int top = 0, bottom = n - 1, left = 0, right = n - 1, num = 1;
        while (top <= bottom && left <= right) {
            for (int j = left; j <= right; j++) matrix[top][j] = num++;
            top++;
            for (int i = top; i <= bottom; i++) matrix[i][right] = num++;
            right--;
            for (int j = right; j >= left; j--) matrix[bottom][j] = num++;
            bottom--;
            for (int i = bottom; i >= top; i--) matrix[i][left] = num++;
            left++;
        }
        return matrix;
    }
    // Time: O(n²) | Space: O(n²)


    // ────────────────────────────────────────────────────────────────
    // 4. Rotate Image (LC #48) | Medium
    // Rotate matrix 90° clockwise in-place.
    // ────────────────────────────────────────────────────────────────
    public void rotate(int[][] matrix) {
        int n = matrix.length;
        // Transpose
        for (int i = 0; i < n; i++)
            for (int j = i + 1; j < n; j++) {
                int temp = matrix[i][j];
                matrix[i][j] = matrix[j][i];
                matrix[j][i] = temp;
            }
        // Reverse each row
        for (int i = 0; i < n; i++) {
            int left = 0, right = n - 1;
            while (left < right) {
                int temp = matrix[i][left];
                matrix[i][left] = matrix[i][right];
                matrix[i][right] = temp;
                left++;
                right--;
            }
        }
    }
    // Time: O(n²) | Space: O(1)


    // ────────────────────────────────────────────────────────────────
    // 5. Transpose Matrix (LC #867) | Easy
    // Return the transpose of the matrix.
    // ────────────────────────────────────────────────────────────────
    public int[][] transpose(int[][] matrix) {
        int m = matrix.length, n = matrix[0].length;
        int[][] result = new int[n][m];
        for (int i = 0; i < m; i++)
            for (int j = 0; j < n; j++)
                result[j][i] = matrix[i][j];
        return result;
    }
    // Time: O(m*n) | Space: O(m*n)


    // ────────────────────────────────────────────────────────────────
    // 6. Diagonal Traverse (LC #498) | Medium
    // Return diagonal traversal of matrix.
    // ────────────────────────────────────────────────────────────────
    public int[] findDiagonalOrder(int[][] mat) {
        int m = mat.length, n = mat[0].length;
        int[] result = new int[m * n];
        int row = 0, col = 0;
        for (int i = 0; i < m * n; i++) {
            result[i] = mat[row][col];
            if ((row + col) % 2 == 0) { // moving up
                if (col == n - 1) row++;
                else if (row == 0) col++;
                else { row--; col++; }
            } else { // moving down
                if (row == m - 1) col++;
                else if (col == 0) row++;
                else { row++; col--; }
            }
        }
        return result;
    }
    // Time: O(m*n) | Space: O(1) excluding output


    // ────────────────────────────────────────────────────────────────
    // 7. Reshape the Matrix (LC #566) | Easy
    // Reshape matrix to r×c.
    // ────────────────────────────────────────────────────────────────
    public int[][] matrixReshape(int[][] mat, int r, int c) {
        int m = mat.length, n = mat[0].length;
        if (m * n != r * c) return mat;
        int[][] result = new int[r][c];
        for (int i = 0; i < m * n; i++) {
            result[i / c][i % c] = mat[i / n][i % n];
        }
        return result;
    }
    // Time: O(m*n) | Space: O(r*c)


    // ────────────────────────────────────────────────────────────────
    // 8. Game of Life (LC #289) | Medium
    // Apply Game of Life rules in-place.
    // ────────────────────────────────────────────────────────────────
    public void gameOfLife(int[][] board) {
        int m = board.length, n = board[0].length;
        int[] dirs = {-1, 0, 1};
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                int liveNeighbors = 0;
                for (int di : dirs) for (int dj : dirs) {
                    if (di == 0 && dj == 0) continue;
                    int ni = i + di, nj = j + dj;
                    if (ni >= 0 && ni < m && nj >= 0 && nj < n
                            && Math.abs(board[ni][nj]) == 1) {
                        liveNeighbors++;
                    }
                }
                if (board[i][j] == 1 && (liveNeighbors < 2 || liveNeighbors > 3))
                    board[i][j] = -1; // was alive, now dead
                if (board[i][j] == 0 && liveNeighbors == 3)
                    board[i][j] = 2;  // was dead, now alive
            }
        }
        for (int i = 0; i < m; i++)
            for (int j = 0; j < n; j++) {
                if (board[i][j] == -1) board[i][j] = 0;
                if (board[i][j] == 2) board[i][j] = 1;
            }
    }
    // Time: O(m*n) | Space: O(1)


    // ────────────────────────────────────────────────────────────────
    // 9. Word Search (LC #79) | Medium
    // Check if word exists in grid (horizontally/vertically adjacent).
    // ────────────────────────────────────────────────────────────────
    public boolean exist(char[][] board, String word) {
        int m = board.length, n = board[0].length;
        for (int i = 0; i < m; i++)
            for (int j = 0; j < n; j++)
                if (dfs(board, word, i, j, 0)) return true;
        return false;
    }
    private boolean dfs(char[][] board, String word, int i, int j, int k) {
        if (k == word.length()) return true;
        if (i < 0 || i >= board.length || j < 0 || j >= board[0].length
                || board[i][j] != word.charAt(k)) return false;
        char temp = board[i][j];
        board[i][j] = '#'; // mark visited
        boolean found = dfs(board, word, i + 1, j, k + 1)
                || dfs(board, word, i - 1, j, k + 1)
                || dfs(board, word, i, j + 1, k + 1)
                || dfs(board, word, i, j - 1, k + 1);
        board[i][j] = temp;
        return found;
    }
    // Time: O(m*n*4^L) | Space: O(L)


    // ────────────────────────────────────────────────────────────────
    // 10. Number of Islands (LC #200) | Medium
    // Count number of islands in grid of '1's and '0's.
    // ────────────────────────────────────────────────────────────────
    public int numIslands(char[][] grid) {
        int count = 0;
        for (int i = 0; i < grid.length; i++)
            for (int j = 0; j < grid[0].length; j++)
                if (grid[i][j] == '1') {
                    count++;
                    dfsIsland(grid, i, j);
                }
        return count;
    }
    private void dfsIsland(char[][] grid, int i, int j) {
        if (i < 0 || i >= grid.length || j < 0 || j >= grid[0].length
                || grid[i][j] != '1') return;
        grid[i][j] = '0';
        dfsIsland(grid, i + 1, j);
        dfsIsland(grid, i - 1, j);
        dfsIsland(grid, i, j + 1);
        dfsIsland(grid, i, j - 1);
    }
    // Time: O(m*n) | Space: O(m*n) worst case


    // ────────────────────────────────────────────────────────────────
    // 11. Max Area of Island (LC #695) | Medium
    // Find max area of an island.
    // ────────────────────────────────────────────────────────────────
    public int maxAreaOfIsland(int[][] grid) {
        int maxArea = 0;
        for (int i = 0; i < grid.length; i++)
            for (int j = 0; j < grid[0].length; j++)
                if (grid[i][j] == 1)
                    maxArea = Math.max(maxArea, dfsArea(grid, i, j));
        return maxArea;
    }
    private int dfsArea(int[][] grid, int i, int j) {
        if (i < 0 || i >= grid.length || j < 0 || j >= grid[0].length
                || grid[i][j] != 1) return 0;
        grid[i][j] = 0;
        return 1 + dfsArea(grid, i + 1, j) + dfsArea(grid, i - 1, j)
                + dfsArea(grid, i, j + 1) + dfsArea(grid, i, j - 1);
    }
    // Time: O(m*n) | Space: O(m*n)


    // ────────────────────────────────────────────────────────────────
    // 12. Surrounded Regions (LC #130) | Medium
    // Capture all regions surrounded by 'X'.
    // ────────────────────────────────────────────────────────────────
    public void solve(char[][] board) {
        int m = board.length, n = board[0].length;
        // Mark border-connected O's
        for (int i = 0; i < m; i++) {
            dfsBorder(board, i, 0);
            dfsBorder(board, i, n - 1);
        }
        for (int j = 0; j < n; j++) {
            dfsBorder(board, 0, j);
            dfsBorder(board, m - 1, j);
        }
        for (int i = 0; i < m; i++)
            for (int j = 0; j < n; j++) {
                if (board[i][j] == 'O') board[i][j] = 'X';
                if (board[i][j] == '#') board[i][j] = 'O';
            }
    }
    private void dfsBorder(char[][] board, int i, int j) {
        if (i < 0 || i >= board.length || j < 0 || j >= board[0].length
                || board[i][j] != 'O') return;
        board[i][j] = '#';
        dfsBorder(board, i + 1, j);
        dfsBorder(board, i - 1, j);
        dfsBorder(board, i, j + 1);
        dfsBorder(board, i, j - 1);
    }
    // Time: O(m*n) | Space: O(m*n)


    // ────────────────────────────────────────────────────────────────
    // 13. Maximal Square (LC #221) | Medium (DP on matrix)
    // Find largest square containing only 1's.
    // ────────────────────────────────────────────────────────────────
    public int maximalSquare(char[][] matrix) {
        int m = matrix.length, n = matrix[0].length, maxSide = 0;
        int[][] dp = new int[m + 1][n + 1];
        for (int i = 1; i <= m; i++)
            for (int j = 1; j <= n; j++)
                if (matrix[i - 1][j - 1] == '1') {
                    dp[i][j] = Math.min(Math.min(dp[i - 1][j], dp[i][j - 1]),
                            dp[i - 1][j - 1]) + 1;
                    maxSide = Math.max(maxSide, dp[i][j]);
                }
        return maxSide * maxSide;
    }
    // Time: O(m*n) | Space: O(m*n)


    // ────────────────────────────────────────────────────────────────
    // 14. Maximal Rectangle (LC #85) | Hard
    // Find largest rectangle containing only 1's.
    // ────────────────────────────────────────────────────────────────
    public int maximalRectangle(char[][] matrix) {
        if (matrix.length == 0) return 0;
        int n = matrix[0].length;
        int[] heights = new int[n];
        int maxArea = 0;
        for (char[] row : matrix) {
            for (int j = 0; j < n; j++) {
                heights[j] = (row[j] == '1') ? heights[j] + 1 : 0;
            }
            maxArea = Math.max(maxArea, largestRectangleInHistogram(heights));
        }
        return maxArea;
    }
    private int largestRectangleInHistogram(int[] heights) {
        Deque<Integer> stack = new ArrayDeque<>();
        int maxArea = 0;
        for (int i = 0; i <= heights.length; i++) {
            int h = (i == heights.length) ? 0 : heights[i];
            while (!stack.isEmpty() && h < heights[stack.peek()]) {
                int height = heights[stack.pop()];
                int width = stack.isEmpty() ? i : i - stack.peek() - 1;
                maxArea = Math.max(maxArea, height * width);
            }
            stack.push(i);
        }
        return maxArea;
    }
    // Time: O(m*n) | Space: O(n)
}
