package assignment;

import java.util.Scanner;

/*
 Given a 2D array of size N x N. Rotate the array 90 degrees anti-clockwise.




Input Format
First line contains a single integer N. Next N lines contain N space separated integers.


Constraints
N < 1000


Output Format
Print N lines with N space separated integers of the rotated array.


Sample Input
4
1 2 3 4
5 6 7 8
9 10 11 12
13 14 15 16
Sample Output
4 8 12 16 
3 7 11 15 
2 6 10 14 
1 5 9 13 
Explanation
Rotate the array 90 degrees anticlockwise.
 */
public class rotate_image {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        int[][] matrix = new int[n][n];
        int[][] matrix1 = new int[n][n];

        for(int i =0 ;i<n ;i++){
            for(int j=0;j<n;j++){
                matrix[i][j] = sc.nextInt();
            }
        }

            int i = 0;
        while (i<n) {
            int h =0;

            for(int x = n-1 ; x >=0 ; x--){
                matrix1[x][i] = matrix[i][h];
                h++;
            }

            i++;
        }

        for(int i =0 ;i<n ;i++){
            for(int j=0;j<n;j++){
                System.out.print(matrix1[i][j]);
            }
            System.out.println();
        }
    }
}
