package assignment.array2d;

import java.util.Arrays;


import java.util.*;
/*
 Given a 2D array, sort each of its rows and print the result.


Input Format
First line contains 2 integers - r & c. Next r lines contains c integers each denoting the matrix elements.


Constraints
1 <= R,C <= 100


Output Format
Print the modified matrix


Sample Input
4 5
13 5 13 9 11 
5 10 11 4 6 
6 10 17 12 16 
8 11 7 18 5 
Sample Output
5 9 11 13 13 
4 5 6 10 11 
6 10 12 16 17 
5 7 8 11 18 
 */
public class rowwise_sort {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
         int n = sc.nextInt();
         int m = sc.nextInt();

         int[][] matrix = new int[n][m];

         for(int i = 0 ; i<matrix.length ; i++){
            for(int j = 0 ; j<matrix[0].length ; j++){
                matrix[i][j] = sc.nextInt();
            }
         }

         int i=0;
        while(i<matrix.length){

            for(int j=0 ; j<matrix[0].length;j++){
                for(int k = 0 ; k<matrix[0].length-1;k++){
                    if (matrix[i][k] > matrix[i][k+1]) {
                        int temp = matrix[i][k+1];
                        matrix[i][k+1] = matrix[i][k];
                        matrix[i][k] = temp;
                    }
                    
                }
            }
            i++;
        }
         for(int z = 0 ; z<matrix.length ; z++){
            for(int j = 0 ; j<matrix[0].length ; j++){
                System.out.print(matrix[z][j] + " ");
            }
            System.out.println();
        }

    }
}
