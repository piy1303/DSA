package assignment.array2d;

import java.util.Scanner;

/*
 Take as input a 2-d array.Print the 2-D array in sprial form clockwise.


Input Format
Two integers M(row) and N(colomn) and further M * N integers(2-d array numbers).


Constraints
Both M and N are between 1 to 100.


Output Format
All M * N integers separated by commas with 'END' written in the end(as shown in example).


Sample Input
4 4
11 12 13 14
21 22 23 24
31 32 33 34
41 42 43 44
Sample Output
11, 12, 13, 14, 24, 34, 44, 43, 42, 41, 31, 21, 22, 23, 33, 32, END
Explanation
For spiral level clockwise traversal, Go for first row-> last column ->last row -> first column and then do the same traversal for the remaining matrix .
 */
public class spiral_matrix2 {
    public static void main(String[] args) {
         Scanner sc =  new Scanner(System.in);
        int n = sc.nextInt();
        int m = sc.nextInt();
        int[][] arr = new int[n][m];
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                arr[i][j] = sc.nextInt();
            }
        }
        
        int top = 0;
        int bottom = n-1;
        int left = 0;
        int right = m-1;
        int total =n*m;

        int count = 0;
        while (count<m*n) {
            for(int i = left ; i<=right && count < total;i++){
                System.out.print(arr[top][i] + ", ");
                count++;
            }
            top++;

            for(int i = top ; i<=bottom && count < total;i++){
                System.out.print(arr[i][right] + ", ");
                count++;
            }
            right--;

            for(int i = right ; i>=left && count < total;i--){
                System.out.print(arr[bottom][i] + ", ");
                count++;
            }
            bottom--;

            for(int i = bottom ; i>=top && count < total;i--){
                System.out.print(arr[i][left] + ", ");
                count++;
            }
            left++;

        }
        System.out.print("END");
    }
}
