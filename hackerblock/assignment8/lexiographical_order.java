package hackerblock.assignment8;

import java.util.Scanner;

/*Take as input N, a number. Write a recursive function which prints counting from 0 to N in lexicographical order. In lexicographical (dictionary) order 10, 100 and 109 will be printed before 11.


Input Format
Enter a number N.


Constraints
None


Output Format
Display all the numbers upto N in a lexicographical order


Sample Input
10
Sample Output
0 1 10 2 3 4 5 6 7 8 9  */
public class lexiographical_order {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        lexi(n, 0);

    }

    public static void lexi(int n , int ans){

        if (ans > n) {
            return;
        }
        System.out.print(ans +" ");

        int i = 0;
        if (ans == 0) {
            i = 1;
        }

        for (; i <= 9; i++) {
            lexi(n, ans * 10 + i);
        }
    }
}
