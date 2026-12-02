package assignment.array2d;

import java.util.*;
public class search_in_2d {
    /*
     Given an n x m matrix, where every row and column is sorted in increasing order, and a number x . Find if element x is present in the matrix or not.


Input Format
First line consists of two space separated integers N and M, denoting the number of element in a row and column respectively. Second line of each test case consists of N*M space separated integers denoting the elements in the matrix in row major order. Third line of each test case contains a single integer x, the element to be searched.


Constraints
1 <= N,M <= 30 0 <= A[i] <= 100


Output Format
Print 1 if the element is present in the matrix, else 0.


Sample Input
3 3
3 30 38
44 52 54
57 60 69
62
Sample Output
0
Explanation
Search the element in the sorted matrix. If the element is present print 1 otherwise print 0. In the sample input,in first case 62 is not present in the matrix so 0 is printed. Similarly, for second case 55 is present in the matrix so 1 is printed.
     */
    public static void main(String args[]) {
         Scanner scn=new Scanner(System.in);
        int m = scn.nextInt();
        int n = scn.nextInt();
        int[][] arr=new int[m][n];
        for (int i=0; i<m; i++){
               for(int j=0; j<n; j++){
                     arr[i][j]=scn.nextInt();
                }
         }
         int k = scn.nextInt();
          System.out.print(searchMatrix(arr, k,n));
    }
    public static int searchMatrix(int[][] matrix, int target ,int n) {

        int nindex = n -1;
        int i= 0;
        while (i<matrix.length && nindex>-1) {
            if (matrix[i][nindex] == target) {
                return 1;
            }
            else if(matrix[i][nindex] < target){
                i++;
            }

            else{
                nindex--;
            }
        }
        
       return 0;
       
    }
}
