package hackerblock.assignment8;

import java.util.Scanner;

/*Given an integer N, now you have to convert all zeros of N to 5.


Input Format
The first Line takes input integer N, denoting the number.


Constraints
1<=N<=10000


Output Format
Print the number after replacing all 0's with 5.


Sample Input
103
Sample Output
153
Explanation
Testcase 1: after replacing 0 with 5 ,number will become 153.
Testcase 2: there is no zero in number so it will remain same. */
public class replace_zero_to_five {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        System.out.println(replace(n, 0));

    }

    public static int replace(int n , int ans){

        if (n == 0) {
            return ans;
        }

        int last = n%10;

        if (last == 0) {
            last =5;
        }

        

        int a = replace(n/10, ans);
        return a *10 +last;
    }
}
