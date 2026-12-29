class Solution {
    public List<List<String>> solveNQueens(int n) {
        List<List<String>> res = new ArrayList<>();
        ArrayList<Integer> board = new ArrayList<>();
        nQueenUtil(1, n, board, res, 0, 0, 0);
        return res;
    }
    
    static boolean isSafe(int row, int col, int rows, int ld, int rd, int n) {
        return !(((rows >> row) & 1) == 1) && !(((ld >> (row + col)) & 1) == 1) 
                && !(((rd >> (row - col + n)) & 1) == 1);
    }

    static void nQueenUtil(int col, int n, ArrayList<Integer> board, 
        List<List<String>> res, int rows, int ld, int rd) {

        if (col > n) {
        List<String> solution = new ArrayList<>();
        for (int row = 1; row <= n; row++) {
            char[] line = new char[n];
            Arrays.fill(line, '.');
            for (int c = 0; c < n; c++) {
                if (board.get(c) == row) {
                    line[c] = 'Q';
                }
            }
            solution.add(new String(line));
        }
        res.add(solution);
        return;
        }

        for (int row = 1; row <= n; ++row) {
            if (isSafe(row, col, rows, ld, rd, n)) {
                board.add(row);
                nQueenUtil(col + 1, n, board, res, 
                    rows | (1 << row), (ld | (1 << (row + col))), 
                    (rd | (1 << (row - col + n))));
                board.remove(board.size() - 1);
            }
        }
    }
}