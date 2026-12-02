package assignment;
/*
 Given a binary number ,help Von Neuman to find out its decimal representation. For eg 000111 in binary is 7 in decimal.


Input Format
The first line contains N , the number of binary numbers. Next N lines contain N integers each representing binary represenation of number.


Constraints
N<=1000 Digits in binary representation is <=16.


Output Format
N lines,each containing a decimal equivalent of the binary number.


Sample Input
4
101
1111
00110
111111
Sample Output
5
15
6
63
Explanation
For binary number fedcba , Decimal number = f * 25 + e * 24 + d * 23 + …..+ a * 20.
 */

import java.util.Scanner;

public class binary_pyramid {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        int n = sc.nextInt();

        long[] arr = new long[n];

        for(int i = 0 ; i<n ; i++){
            arr[i]=sc.nextInt();
        }

        for(int i =0 ; i<arr.length ; i++){

            long sum =0; int k = 1;

            long number = arr[i];

            while (number>0) {

                long last = number%10;

                sum += last * k;

                k *= 2;

                number /= 10 ;

            }

            System.out.println(sum);
        }


    }
}
