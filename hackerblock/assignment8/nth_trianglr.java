package hackerblock.assignment8;

import java.util.Scanner;

import recursion.one_work_rescursion.sum;

/*Take as input N, a number. Write a recursive function to find Nth triangle where 1st triangle is 1, 2nd triangle is 1 + 2 = 3, 3rd triangle is 1 + 2 + 3 = 6, so on and so forth. Print the value returned.


Input Format
Integer N is the single line of input.


Constraints
1 <= N <= 100


Output Format
Print the output as a single integer which is the nth triangle.


Sample Input
3
Sample Output
6 */
public class nth_trianglr {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int no_of_times = sc.nextInt();

        System.out.println(trio(no_of_times, 1, 0));
    }

    public static int trio(int no_of_times , int k , int sum){

        if (k > no_of_times) {
            return sum;
        }

        return trio(no_of_times, k + 1 , sum + k);
    }
}
