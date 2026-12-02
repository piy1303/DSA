package leetcode.Hard;

import java.util.ArrayList;
import java.util.List;

// 37. Sudoku Solver
class leetcode37 {

    public static void main(String[] args) {
        
    }

    public static void solve(char[][] mat , int row , int col , List<String> ll, List<List<String>> ans){

        if(row == 9){
            Display(ans);
            return;
        }

        if (col == 9) {
            col =0;
            row++;
            ans.add(new ArrayList(ll));
        }

        if (mat[row][col] != '.') {
            ll.add(mat[row][col]+"");
            return;
        }

        else{

            for (int val = 1; val <= 9; val++) {

                if (isSafe(mat, row, col, val)) {

                    ll.add(val+"");

                    solve(mat, row, col+1, ll, ans);

                    ll.remove(ll.size()-1);
                }
            }
        }

        

    }

    public static boolean isSafe(char[][] mat , int row , int col , int val){

        //for row
        for (int i = 0; i < mat[0].length; i++) {
            if ((int)mat[row][i] == val) {
                return false;
            }
        }

        //for col
        for (int i = 0; i < mat.length; i++) {
            if ((int)mat[i][col] == val) {
                return false;
            }
        }

        int r = row - row%3;
        int c = col - col%3;

        for (int i = r; i < r+3; i++) {
            for (int j = c; j < c+3; j++) {
                if (mat[i][j] == val) {
                    return false;
                }
            }
        }

        return true;
    }

    public static void Display(List<List<String>> ans){

        for (List<String> list : ans) {
            System.out.println(list);
        }
        
    }
}