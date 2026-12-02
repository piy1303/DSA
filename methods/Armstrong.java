package methods;

import java.util.Scanner;

/*
 Is Armstrong Number
Take the following as input.


A number

Write a function which returns true if the number is an armstrong number and false otherwise, where Armstrong number is defined as follows.


A positive integer of n digits is called an Armstrong number of order n (order is number of digits) if.


abcd... = pow(a,n) + pow(b,n) + pow(c,n) + pow(d,n) + ....


1634 is an Armstrong number as 1634 = 1^4 + 6^4 + 3^4 + 4^4


371 is an Armstrong number as 371 = 3^3 + 7^3 + 1^3


Input format

Single line input containing an integer


Output format

Print boolean output for each testcase. 

"true" if the given number is an Armstrong Number, else print "false".


Example 1

Input

371


Output

true


Explanation

Use functions. Write a function to get check if the number is armstrong number or not. Numbers are armstrong if it is equal to sum of  each digit raised to the power of number of digits.


Constraints

0 < N < 1000000000
 */
public class Armstrong {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n =sc.nextInt();
        System.out.println(rem(n));


    

    }

    
    public static boolean rem(int n){
        int co = digits(n);
        int sum=0;
        int temp =n;
        while (n>0) {
            int rem = n%10;
            sum = (int) (sum  + Math.pow(rem, co));
            n = n/10;
        }
        

        if (sum==temp) {
            return true;
        }
        else{
            return false;
        }
    }

    public static int digits(int n){
         int count = 0;
        while (n>0) {
            n= n/10;
            count++;
        }
        return count;
    }
    


}
