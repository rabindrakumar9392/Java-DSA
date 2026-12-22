import java.util.ArrayList;
import java.util.List;

class Solution {

    public boolean isValid(int row, int col, char[][] arr, int n) {
        // Vertical
        for (int i = 0; i < row; i++) {
            if (arr[i][col] == 'Q') return false;
        }

        // Left diagonal
        for (int i = row - 1, j = col - 1; i >= 0 && j >= 0; i--, j--) {
            if (arr[i][j] == 'Q') return false;
        }

        // Right diagonal
        for (int i = row - 1, j = col + 1; i >= 0 && j < n; i--, j++) {
            if (arr[i][j] == 'Q') return false;
        }

        return true;
    }

    public List<List<String>> solveNQueens(int n) {
        char[][] arr = new char[n][n];
        List<List<String>> ans = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                arr[i][j] = '.';
            }
        }

        solve(0, arr, ans, n);
        return ans;
    }

    public void solve(int row, char[][] arr, List<List<String>> ans, int n) {
        if (row == n) {
            List<String> ds = new ArrayList<>();
            for (int i = 0; i < n; i++) {
                ds.add(new String(arr[i]));
            }
            ans.add(ds);
            return;
        }

        for (int i = 0; i < n; i++) {
            if (isValid(row, i, arr, n)) {
                arr[row][i] = 'Q';
                solve(row + 1, arr, ans, n);
                arr[row][i] = '.';
            }
        }
    }
}