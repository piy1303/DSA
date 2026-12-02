
import java.util.Scanner;


/*
                                3747. Count Distinct Integers After Removing Zeros

You are given a positive integer n.

For every integer x from 1 to n, we write down the integer obtained by removing all zeros from the decimal representation of x.

Return an integer denoting the number of distinct integers written down.

 

Example 1:

Input: n = 10

Output: 9

Explanation:

The integers we wrote down are 1, 2, 3, 4, 5, 6, 7, 8, 9, 1. There are 9 distinct integers (1, 2, 3, 4, 5, 6, 7, 8, 9).

Example 2:

Input: n = 3

Output: 3

Explanation:

The integers we wrote down are 1, 2, 3. There are 3 distinct integers (1, 2, 3).

 

Constraints:

1 <= n <= 1015
*/
public class leeetcode3747 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        int n = sc.nextInt();

        System.out.println(count(n));
    }

    public static int count(int n){

       
        boolean[] seen = new boolean[n+1];
        int count = 0;


        for(int i = 1 ; i <= n ;i++){

            int clean = cleaned(i);

            if (seen[clean] == false) {
                
                seen[clean] = true;
                count++;
            }
        }

        return count;

    }


    public static int cleaned(int i){

        int ans = 0;
        int k =1; 

        while (i>0){

            int last = i%10;

            if (last!=0) {
                ans = ans + last * k;
                k *= 10;
            }

            i /= 10;
        } 

        return ans;
    }
}
