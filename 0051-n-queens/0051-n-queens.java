import java.util.*;

class Solution {

    public boolean isSafe(
        int row, int col, char[][] board, int n
    ) {

        // Check upper column
        for (int i = 0; i < row; i++) {
            if (board[i][col] == 'Q') {
                return false;
            }
        }

        // Check upper-left diagonal
        int i = row - 1;
        int j = col - 1;

        while (i >= 0 && j >= 0) {
            if (board[i][j] == 'Q') {
                return false;
            }
            i--;
            j--;
        }

        // Check upper-right diagonal
        i = row - 1;
        j = col + 1;

        while (i >= 0 && j < n) {
            if (board[i][j] == 'Q') {
                return false;
            }
            i--;
            j++;
        }

        return true;
    }

    public void solve(
        int row, char[][] board, int n,
        List<List<String>> ans
    ) {

        // All queens successfully placed
        if (row == n) {
            List<String> result = new ArrayList<>();

            for (int i = 0; i < n; i++) {
                result.add(new String(board[i]));
            }

            ans.add(result);
            return;
        }

        // Try every column in this row
        for (int col = 0; col < n; col++) {

            if (isSafe(row, col, board, n)) {

                // Choose
                board[row][col] = 'Q';

                // Explore
                solve(row + 1, board, n, ans);

                // Undo
                board[row][col] = '.';
            }
        }
    }

    public List<List<String>> solveNQueens(int n) {

        List<List<String>> ans = new ArrayList<>();

        char[][] board = new char[n][n];

        for (int i = 0; i < n; i++) {
            Arrays.fill(board[i], '.');
        }

        solve(0, board, n, ans);

        return ans;
    }
}