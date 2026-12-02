package leetcode;
/*
                                                    240. Search a 2D Matrix II   --> 74 hw

Write an efficient algorithm that searches for a value target in an m x n integer matrix matrix. This matrix has the following properties:

Integers in each row are sorted in ascending from left to right.
Integers in each column are sorted in ascending from top to bottom.
 

Example 1:


Input: matrix = [[1,4,7,11,15],[2,5,8,12,19],[3,6,9,16,22],[10,13,14,17,24],[18,21,23,26,30]], target = 5
Output: true
Example 2:


Input: matrix = [[1,4,7,11,15],[2,5,8,12,19],[3,6,9,16,22],[10,13,14,17,24],[18,21,23,26,30]], target = 20
Output: false
 

Constraints:

m == matrix.length
n == matrix[i].length
1 <= n, m <= 300
-109 <= matrix[i][j] <= 109
All the integers in each row are sorted in ascending order.
All the integers in each column are sorted in ascending order.
-109 <= target <= 109
 

 */
public class search_2d_matrix_240 {
    public static void main(String[] args) {
        int[][] matrix = {{1,3,5,7},{10,11,16,20},{23,30,34,60}};
        int target = 3 ;
        System.out.println(matrix(matrix, target));

    }

    public static boolean matrix(int[][] arr , int target){

        int row =0;
        int col = arr[0].length-1;

        while (row<arr.length && col>-1) {
            
            if(arr[row][col] == target){
                return true;
            }

            else if(arr[row][col] > target){
                col--;
            }

            else{
                row++;
            }

        }
        
        return false;
        
    }
}
