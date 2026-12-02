package assignment;
/*
 Input Format
First line contains an integer n representing number of elements. Next line contains n integers denoting array elements.


Constraints
1 <= nums.length <= 1000
-10^6 <= nums[i] <= 10^6


Output Format
An integer representing running sum array of the given array


Sample Input
4
1 2 3 4
Sample Output
1 3 6 10
Explanation
Running sum is obtained as follows: [1, 1+2, 1+2+3, 1+2+3+4].
 */

import java.util.Scanner;

public class Running_Sum_of_Array {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];

        for(int i = 0 ; i < n ; i++){
            arr[i] = sc.nextInt();
        }

        int sum = arr[0];
        arr[0] = sum;

        for(int j = 1 ; j < n ; j++){
            sum += arr[j];
            arr[j] = sum;
        }

        for(int k = 0 ; k < n ; k++){
            System.out.print(arr[k] + " ");
        }
    }
}
