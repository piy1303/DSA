package leetcode.Hard;

public class n_queens {
    public static void main(String[] args){
        
    }

    public static void queen(boolean[][] mat , int tq , int row) {
        
        if (tq == 0) {
            Display(mat);
            return;
        }

        for (int col = 0; col < mat.length; col++) {
            if (isSafe(mat , row , col)) {
                mat[row][col] = true;
                queen(mat, tq-1, row+1);
                mat[row][col] = false;
            }
        }
    }
    

    public static boolean isSafe(boolean[][] mat , int row , int col){

        //top
        for(int t = 0 ; t < row ; t++){
            if (mat[t][col]== true) {
                return false;
            }
        }

        //right diagonal
        int r = row; int c = col;

        while (r>=0 && c < mat[0].length) {
            if (mat[r][c]== true) {
                return false;
            }
            r--;c++;
        }

        //left diagonal
        r= row;
        c = col;

        while (r>=0 && c >= 0) {
            if (mat[r][c]== true) {
                return false;
            }
            r--;c--;
        }
        
        return true;
    }

    public static void Display(boolean[][] mat){

        for (int i = 0; i < mat.length; i++) {
            for (int j = 0; j < mat.length; j++) {
                if (mat[i][j] == false) {
                    System.out.print(".");
                }
                else{
                    System.out.print("Q");
                }
            }
            System.out.println();
        }
    }
}
