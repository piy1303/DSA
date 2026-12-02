 package assignment.array2d;

/*
 Take as input a two-d array. Wave print it row-wise.


Input Format
Two integers M(row) and N(column) and further M * N integers(2-d array numbers).


Constraints
Both M and N are between 1 to 10.


Output Format
All M * N integers are seperated by commas with 'END' written in the end(as shown in example).


Sample Input
4 4
11 12 13 14
21 22 23 24
31 32 33 34
41 42 43 44
Sample Output
11, 12, 13, 14, 24, 23, 22, 21, 31, 32, 33, 34, 44, 43, 42, 41, END
 */

import java.util.Scanner;

public class print_rowise {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int m = sc.nextInt();

        int[][] matrix = new int[n][m];

        for(int l =0 ; l<n ; l++){
            for(int p =0 ; p<m ; p++){
                matrix[l][p] = sc.nextInt();
            }
        }

        int i = 0; int h;

        while (i<n) {
            
            if (i%2==0) {
                h = 0;

                for(int j = h ; j < matrix[0].length ; j++){
                    System.out.print(matrix[i][j] + ", ");
                }
            }

            else{

                h = m-1;

                for(int j = h ; j >= 0 ; j--){
                    System.out.print(matrix[i][j] + ", ");
                }
            }

            i++;
        }
        System.out.print("END");
        
    }
}
