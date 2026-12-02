package leetcode.Hard;
/*
                                 3197. Find the Minimum Area to Cover All Ones II

You are given a 2D binary array grid. You need to find 3 non-overlapping rectangles having non-zero areas with horizontal and vertical sides such that all the 1's in grid lie inside these rectangles.

Return the minimum possible sum of the area of these rectangles.

Note that the rectangles are allowed to touch.

 

Example 1:

Input: grid = [[1,0,1],[1,1,1]]

Output: 5

Explanation:



The 1's at (0, 0) and (1, 0) are covered by a rectangle of area 2.
The 1's at (0, 2) and (1, 2) are covered by a rectangle of area 2.
The 1 at (1, 1) is covered by a rectangle of area 1.
Example 2:

Input: grid = [[1,0,1,0],[0,1,0,1]]

Output: 5

Explanation:



The 1's at (0, 0) and (0, 2) are covered by a rectangle of area 3.
The 1 at (1, 1) is covered by a rectangle of area 1.
The 1 at (1, 3) is covered by a rectangle of area 1.
 

Constraints:

1 <= grid.length, grid[i].length <= 30
grid[i][j] is either 0 or 1.
The input is generated such that there are at least three 1's in grid.
 */ 
public class min_area_to_cover_all3 {
    public static void main(String[] args) {
        
    }

    public static int backtrack(int[][] mat){

        int n = mat.length;
        int m = mat[0].length;
        int res = Integer.MAX_VALUE;

        //case - 1    
        /*                                                   -------
                                                             |     |
                                                             -------
                                                             |     |
                                                             -------
                                                             |     |
                                                             -------                     */

        for (int i = 0; i < n; i++) {
            for (int j = i+1; j+1 < n; j++) {
                res = Math.min(res,area(mat,0,0,i,m-1) + area(mat, i+1, 0, j, m-1) + area(mat, j+1, 0, n-1, m-1));
            }
        }

        //case - 2                                            -------------
        /*                                                   |    |    |   |
                                                             |    |    |   |
                                                             |    |    |   |
                                                             |    |    |   |
                                                             |    |    |   |
                                                             |    |    |   |
                                                             |    |    |   |
                                                             ---------------       */

        for (int i = 0; i < m; i++) {
            for (int j = i+1; j+1 < m; j++) {
                res = Math.min(res,area(mat,0,0,n-1,i) + area(mat,0,i+1,n-1,j) + area(mat,0,j+1,n-1,m-1));
            }
        }


        //case - 3                                            -------------
        /*                                                   |     |      |
                                                             |     |      |
                                                             |     |      |
                                                             |------------|
                                                             |            |
                                                             |            |
                                                             |            |
                                                             --------------      */

        for (int i = 0; i+1 < n; i++) {
            for (int j = 0; j+1 < m; j++) {
                res = Math.min(res,area(mat,0,0,i,j) + area(mat,0,j+1,i,m-1) + area(mat,i+1,0,n-1,m-1));
            }
        }

         //case - 4  
         /*                                                   -----------
                                                             |           |
                                                             |           |
                                                             |-----------|
                                                             |     |     |
                                                             |     |     |
                                                             |     |     |
                                                              ------------    */

        for (int i = 0; i+1 < n; i++) {
            for (int j = 0; j+1 < m; j++) {
                res = Math.min(res,area(mat,0,0,i,m-1) + area(mat,i+1,0,n-1,j) + area(mat,i+1,j+1,n-1,m-1));
            }
        }

         //case - 5 
         /*                                                   -----------
                                                             |     |     |
                                                             |     |     |
                                                             |     |-----|
                                                             |     |     |
                                                             |     |     |
                                                             |     |     |
                                                             -------------    */

        for (int i = 0; i+1 < n; i++) {
            for (int j = 0; j+1 < m; j++) {
                res = Math.min(res,area(mat,0,0,n-1,j) + area(mat,0,j+1,i,m-1) + area(mat,i+1,j+1,n-1,m-1));
            }
        }

        //case - 6 
         /*                                                   -----------
                                                             |     |     |
                                                             |     |     |
                                                             |-----|     |
                                                             |     |     |
                                                             |     |     |
                                                             |     |     |
                                                             -------------                                                          */

        for (int i = 0; i+1 < n; i++) {
            for (int j = 0; j+1 < m; j++) {
                res = Math.min(res,area(mat,0,0,i,j) + area(mat,i+1,0,n-1,j) + area(mat,0,j+1,n-1,m-1));
            }
        }




        return res;
    }

    public static int area(int[][] arr , int cr , int cc , int er ,int ec){

        int row = Integer.MAX_VALUE;
        int row1 = Integer.MIN_VALUE;
        int col1 = Integer.MAX_VALUE;
        int col2 = Integer.MIN_VALUE;
        int len1 =0 ; int len2 =0;

        for(int i = cr ; i <= er ;i++){
            for (int j = cc; j <= ec; j++) {
                if (arr[i][j]==1) {
                    row = Math.min(row,i);
                    row1 = Math.max(row1 , i);
                    col1 = Math.min(col1, j);
                    col2 = Math.max(col2, j);
            }
        }

            len1 = row1 - row +1;
            len2 = col2 - col1 +1;

        } 
        return len1*len2;
    }
}
