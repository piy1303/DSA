package assignment.array2d;

import java.util.Scanner;

/*
 Take as input a 2-d array. Print the 2-D array in spiral form anti-clockwise.


Input Format
Two integers M(row) and N(colomn) and further M * N integers(2-d array numbers).


Constraints
Both M and N are between 1 to 10.


Output Format
All M * N integers separated by commas with 'END' written in the end(as shown in example).


Sample Input
4 4
11 12 13 14
21 22 23 24
31 32 33 34
41 42 43 44
Sample Output
11, 21, 31, 41, 42, 43, 44, 34, 24, 14, 13, 12, 22, 32, 33, 23, END
Explanation
For spiral level anti-clockwise traversal, Go for first column-> last row ->last column-> first row and then do the same traversal for the remaining matrix .


 */
public class spiral_matrix {
    public static void main(String args[]) {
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

        int count = 0;
        while (count<m*n) {
            for(int i = top ; i<=bottom;i++){
                System.out.print(arr[i][left] + ", ");
                count++;
            }
            left++;

            for(int i = left ; i<=right ;i++){
                System.out.print(arr[bottom][i] + ", ");
                count++;
            }
            bottom--;

            for(int i = bottom ; i>=top ;i--){
                System.out.print(arr[i][right] + ", ");
                count++;
            }
            right--;

            for(int i = right ; i>=left ;i--){
                System.out.print(arr[top][i] + ", ");
                count++;
            }
            top++;

        }
        System.out.print("END");
    }
}
