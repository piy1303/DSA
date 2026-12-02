package methods;
/*
 *Sample Input
123456789
Sample Output
987654321
Explanation
You've to calculate the reverse in a number, not just print the reverse.
 */

import java.util.Scanner;

public class reverse {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n= sc.nextInt();
        System.out.println(reverse(n));
    }
   
    public static int reverse(int n){
        int reverse=0;
        int count = count(n);

        while (n>0) {
            int last =n%10;
            reverse +=  last*Math.pow(10, count-1);
            count--;
            n=n/10;
        }

        return reverse;
    }

    public static int count(int n){
        int count =0;

        while (n>0) {
            n=n/10;
            count++;
        }
        return count;
    }
}
