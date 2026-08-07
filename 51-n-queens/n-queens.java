import java.util.*;

class Solution {

    List<List<String>> ans = new ArrayList<>();

    public boolean isSafe(int row, int col, char[][] board) {

        // Vertically Up
        for(int i = row - 1; i >= 0; i--) {
            if(board[i][col] == 'Q') {
                return false;
            }
        }

        // Diagonally Up Left
        for(int i = row - 1, j = col - 1; i >= 0 && j >= 0; i--, j--) {
            if(board[i][j] == 'Q') {
                return false;
            }
        }

        // Diagonally Up Right
        for(int i = row - 1, j = col + 1; i >= 0 && j < board.length; i--, j++) {
            if(board[i][j] == 'Q') {
                return false;
            }
        }

        return true;
    }

    public void nQueen(int row, char[][] board) {

        // Base Case
        if(row == board.length) {

            List<String> temp = new ArrayList<>();

            for(int i = 0; i < board.length; i++) {
                temp.add(new String(board[i]));
            }

            ans.add(temp);
            return;
        }

        // Try every column
        for(int j = 0; j < board.length; j++) {

            if(isSafe(row, j, board)) {

                board[row][j] = 'Q';

                nQueen(row + 1, board);

                board[row][j] = '.';
            }
        }
    }

    public List<List<String>> solveNQueens(int n) {

        char[][] board = new char[n][n];

        // Initialize board
        for(int i = 0; i < n; i++) {
            for(int j = 0; j < n; j++) {
                board[i][j] = '.';
            }
        }

        nQueen(0, board);

        return ans;
    }
}