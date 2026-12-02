package assignment;
/*
 You are given n stalls positioned at specific distances along a straight line.Your task is to place c cows in these stalls such that the minimum distance betweeany two cows is maximized.


Input Format
The first line contains two integers n (number of stalls) and c (number of cows).
The second line contains n integers, x1, x2, …, xn, representing the positions of the stalls.

Constraints
2 ≤ n ≤ 105 (number of stalls)
2 ≤ c ≤ n (number of cows)
1 ≤ xi ≤ 109 (stall positions)
xi are guaranteed to be unique.

Output Format
Output a single integer: the maximum minimum distance between any two cows.


Sample Input
5 3
1 2 9 4 8
Sample Output
3
Explanation
The stalls are at positions [1, 2, 4, 8, 9] (sorted).. Placing the cows at positions [1, 4, 8] gives a minimum distance of 3,which is the maximum achievable.
 */

import java.util.Arrays;
import java.util.Scanner;

public class aggresive_coww {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int size = sc.nextInt();

        int cow_count = sc.nextInt();

        int[] farm = new int[size];

        for(int i =0 ; i<farm.length ; i++ ){
            farm[i] = sc.nextInt();
        }

        Arrays.sort(farm);

        System.out.println(binary_search(farm, cow_count));
    }    

    public static int binary_search(int[] farm , int cow_count){

        int high = (farm.length-1) - farm[0];
        int low = 0;
        int answer = 0;

        while (low<=high) {
            int mid = (high + low) / 2 ;

            if (isPOSSIBLE(farm, cow_count, mid)) {
                answer = mid;

                low = mid + 1 ;
            }

            else{
                high = mid - 1 ;
            }
        }

        return answer ;
    }

    public static boolean isPOSSIBLE(int[] farm , int cow_count , int mid){

        int cow = 1 ;
        int position_of_last_seated_cow = farm[0];

        for(int i = 1 ; i<farm.length ; i++){

            if (farm[i] - position_of_last_seated_cow >= mid) {
                cow++;
                position_of_last_seated_cow = farm[i];
            }

            if (cow==cow_count) {
                return true;
            }
        }

        return false;

    }
}

