class Solution {
    public int totalNQueens(int n) {
        return count(0, n, 0, 0, 0);
    }

    private int count(int col, int n, int rows, int ld, int rd) {
    if (col == n) {
        return 1;
    }

    int total = 0;
    for (int row = 0; row < n; row++) {
        int d1 = row + col;
        int d2 = row - col + n - 1;

        if ((rows & (1 << row)) == 0
                && (ld & (1 << d1)) == 0
                && (rd & (1 << d2)) == 0) {
            total += count(col + 1, n,
                    rows | (1 << row),
                    ld | (1 << d1),
                    rd | (1 << d2));
            }
        }
        return total;
    }
}