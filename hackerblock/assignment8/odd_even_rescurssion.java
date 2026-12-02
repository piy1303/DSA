package hackerblock.assignment8;

import java.util.Scanner;

import assignment.array2d.boolean_matrix;
import assignment.array2d.piyush_magic_wand;
/*Odd Even Using Recursion

Take as input N, a number. Print odd numbers in decreasing sequence (up until 0) and even numbers in increasing sequence (up until N) using Recursion


Input Format

Constraints
1 <= N <=1000


Output Format

Sample Input
5
Sample Output
5
3
1
2
4 */
public class odd_even_rescurssion {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        odd_even(n, false , n);
    }

    public static void odd_even(int n , boolean seen , int copy){

        if (seen == false && n == 1) {
            System.out.println(n);
            seen = true;
        }

         if (seen == true && n > copy) {
            return;
         }


        if (seen == false && n%2 != 0) {
            System.out.println(n);
        }

        if (seen == true && n%2 == 0) {
            System.out.println(n);
        }

        if (seen) {
            odd_even(n+1, seen , copy);
        }

        else{
            odd_even(n-1 , seen , copy);
        }
        
        
    }
}
