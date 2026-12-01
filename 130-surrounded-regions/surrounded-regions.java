class Solution {
    static int[] x = { -1, 1, 0, 0 };
    static int[] y = { 0, 0, -1, 1 };

    public void solve(char[][] board) {

        int n = board.length;
        int m = board[0].length;

        // first row ->
        for (int j = 0; j < m; j++) {
            if (board[0][j] == 'O') {
                dfs(board, 0, j, n, m);
            }
        }

        // last row ->
        for (int j = 0; j < m; j++) {
            if (board[n - 1][j] == 'O') {
                dfs(board, n - 1, j, n, m);
            }
        }

        // first col ->
        for (int i = 0; i < n; i++) {
            if (board[i][0] == 'O') {
                dfs(board, i, 0, n, m);
            }
        }

        // last col ->
        for (int i = 0; i < n; i++) {
            if (board[i][m - 1] == 'O') {
                dfs(board, i, m - 1, n, m);
            }
        }

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                if (board[i][j] == '#') {
                    board[i][j] = 'O';
                } else {
                    board[i][j] = 'X';
                }
            }
        }

        return;
    }

    public static boolean isValid(char[][] borad, int i, int j, int n, int m) {
        if (i < 0 || i >= n || j < 0 || j >= m) {
            return false;
        }

        return true;
    }

    public static void dfs(char[][] board, int i, int j, int n, int m) {

        board[i][j] = '#';

        for (int k = 0; k < 4; k++) {
            int row = i + x[k] ;
            int col = j + y[k] ;

            if (isValid(board, row, col, n, m) && board[row][col] == 'O') {
                dfs(board, row, col, n, m);
            }

        }

        return;

    }
}