package pratice;

import java.util.Scanner;

public class suduko {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int[][] mat = new int[9][9];

        for (int i = 0; i < mat.length; i++) {
            for (int j = 0; j < mat.length; j++) {
                mat[i][j] = sc.nextInt();
            }
        }
        

        fill_suduko(mat, 0, 0, 8, 8);

    }

    public static void fill_suduko(int[][] mat , int cr , int cc , int er  , int ec){

        if (cc > ec) {
            cc = 0;
            cr++;
        }

        if (cr > er) {
            for (int i = 0; i < mat.length; i++) {
                for (int j = 0; j < mat[0].length; j++) {
                    System.out.print(mat[i][j] + " ");
                }
                System.out.println();
            }
            return;
        }

        if (mat[cr][cc] != 0) {
            fill_suduko(mat, cr, cc+1, er, ec);
            return;
        }

        else{
            for (int i = 1; i <= 9; i++) {
                if (isSafe(mat, cr,cc,er,ec,i)) {
                    mat[cr][cc] = i;
                    fill_suduko(mat, cr, cc+1, er, ec);
                    if(cr >= 8){
                        return;
                    }
                    mat[cr][cc]=0;
                }

            }    
        }

    }

    public static boolean isSafe(int[][] mat , int cr , int cc , int er  , int ec , int val){

        //row check

        for(int c = 0; c <= ec ; c++){
            if (mat[cr][c] == val) {
                return false;
            }
        }

        //column check
        for (int r = 0; r <= er; r++) {
            if (mat[r][cc] == val) {
                return false;
            }
        }

        //self matrix check
        int row1 = cr - cr%3;
        int col1 = cc - cc%3;

        for (int i = row1; i < row1+3; i++) {
            for (int j = col1; j < col1+3; j++) {
                if (mat[i][j] == val) {
                    return false;
                }
            }
        }

        return true;
    }
}