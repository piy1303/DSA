package assignment;
/*
 Luke Skywalker gave Chewbacca an integer number x. Chewbacca isn't good at numbers but he loves inverting digits in them. Inverting digit t means replacing it with digit 9 - t.

Help Chewbacca to transform the initial number x to the minimum possible positive number by inverting some (possibly, zero) digits. The decimal representation of the final number shouldn't start with a zero.


Input Format
The first line contains a single integer x (1 ≤ x ≤ 10^18) — the number that Luke Skywalker gave to Chewbacca.


Constraints
x <= 100000000000000000


Output Format
Print the minimum possible positive number that Chewbacca can obtain after inverting some digits. The number shouldn't contain leading zeroes.


Sample Input
4545
Sample Output
4444
Explanation
There are many numbers form after inverting the digit. For minimum number, check if inverting digit is less than or greater than the original digit. If it is less, then invert it otherwise leave it.
 */

import java.util.Scanner;

public class Chewbacca_number {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        long x =sc.nextLong();
        System.out.println(min_possible(x));
    }
    public static long min_possible(long x){
        long result = 0;
        long multiplier = 1;

        while (x>0) {

            long digit = x%10;
            long invert = 9 - digit;
            
            if (invert<digit) {
                if (x < 10 && invert ==0) {
                    result += digit *multiplier;
                }
                else{
                    result += invert * multiplier;
                }
            }
            else{
                result += digit * multiplier;
            }

            multiplier *= 10;
            x /= 10;
            
        }
        return result;
    }
}
