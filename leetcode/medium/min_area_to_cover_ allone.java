package leetcode.medium;
/*
                                        3195. Find the Minimum Area to Cover All Ones I

You are given a 2D binary array grid. Find a rectangle with horizontal and vertical sides with the smallest area, such that all the 1's in grid lie inside this rectangle.

Return the minimum possible area of the rectangle.

 

Example 1:

Input: grid = [[0,1,0],[1,0,1]]

Output: 6

Explanation:



The smallest rectangle has a height of 2 and a width of 3, so it has an area of 2 * 3 = 6.

Example 2:

Input: grid = [[1,0],[0,0]]

Output: 1

Explanation:



The smallest rectangle has both height and width 1, so its area is 1 * 1 = 1.

 

Constraints:

1 <= grid.length, grid[i].length <= 1000
grid[i][j] is either 0 or 1.
The input is generated such that there is at least one 1 in grid.
 */
public class min_area_to_cover_allone {
    public static void main(String[] args) {
        
    }

    public static int area(int[][] arr){

        int row =0;
        int row1 = arr.length-1;
        int col1 = 0;
        int col2 = arr[0].length -1;
        int area  = 0;
        int len1 =0 ; int len2 =0;

        for(int i = 0 ; i < arr.length;i++){
            for (int j = 0; j < arr[0].length; j++) {
                if (arr[i][j]==1) {
                    row = Math.min(row,i);
                    row1 = Math.max(row1 , i);
                    col1 = Math.min(col1, j);
                    col2 = Math.max(col2, j);
            }
        }

         len1 = row1 - row;
         len2 = col2 - col1;


    }
     return len1*len2;
}
}
