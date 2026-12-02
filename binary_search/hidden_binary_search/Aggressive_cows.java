package binary_search.hidden_binary_search;
/*
 Farmer John has built a new long barn, with N (2 ≤ N ≤ 100,000) stalls. The stalls are located along a straight line at positions x1 ... xN (0 ≤ xi ≤ 1,000,000,000).

His C (2 ≤ C ≤ N) cows don't like this barn layout and become aggressive towards each other once put into a stall. To prevent the cows from hurting each other, FJ wants to assign the cows to the stalls, such that the minimum distance between any two of them is as large as possible. What is the largest minimum distance?

Input
t – the number of test cases, then t test cases follows.

Line 1: Two space-separated integers: N and C
Lines 2..N+1: Line i+1 contains an integer stall location, xi
Output
For each test case output one integer: the largest minimum distance.

Example
Input:
1
5 3
1
2
8
4
9

Output:
3
Explanation
FJ can put his 3 cows in the stalls at positions 1, 4 and 8, resulting in a minimum distance of 3.
 */

import java.util.*;

public class Aggressive_cows {
    public static void main(String[] args) {


        Scanner sc = new Scanner(System.in);

        int t =sc.nextInt();

        int l=0;

        while (l<t) {
            int no_stall = sc.nextInt();
        int no_cows = sc.nextInt();

        int[] stall = new int[no_stall];

        for(int i=0; i<stall.length ; i++){
            stall[i] = sc.nextInt();
        }

        Arrays.sort(stall);

        System.out.println(max_distance(stall, no_cows));
            l++;
        }
        
    }
    public static int max_distance(int[] stall , int no_cows){

        int n = stall.length;
        int low = 0;
        int high = stall[n-1] - stall[0];
        int answer = 0;

        while (low<= high) {
            int mid = (low+high)/2;

            if (it_is_possible(stall,no_cows,mid)) {

                answer = mid;

                low = mid + 1;
            }

            else{
                high = mid -1 ;
            }
        }

        return answer;
    }


    public static boolean it_is_possible(int[] stall , int no_cows , int mid){

        int cow = 1;
        int position_of_last_seated_cow = stall[0];

        for(int i = 1 ; i< stall.length;i++){

            if (stall[i] - position_of_last_seated_cow >= mid) {
                cow++;
                position_of_last_seated_cow = stall[i];
            }

            if (no_cows == cow) {
                return true;
            }
        }
        


        return false;

    }
}
