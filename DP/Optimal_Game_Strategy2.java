/*
                                                            Optimal Game Strategy-II
Piyush and Nimit are playing a coin game. They are given n coins with values x1, x2 .... xn where 'n' is always even. They take alternate terms. In each turn, a player picks either the first coin or the last coin from the row and removes it from the row. The value of coin is received by that player. Determine the maximum value that Piyush can win with if he moves first. Both the players play optimally.


Input format

First line contains the number of coins 'n'. 
Second line contains n space separated integers where ith index denotes the value of ith coin.


Output format

Print a single line with the maximum possible value that Piyush can win with.


Example 1

Input

4
1 2 3 4


Output

6


Explanation

Piyush will pick the coin 4. Then Nimit can pick either 1 or 3. In both the cases Piyush picks coin 2 and wins with a total of 6.


Constraints

1 < N <= 10000 , N is always even

0 <= Ai <= 1000000
*/

public class Optimal_Game_Strategy2 {
    public static void main(String[] args) {
        
        int[] arr = {1,2,3,4,5,6};

        int[][] dp = new int[arr.length][arr.length];

        System.out.println(f(arr, 0, arr.length-1, dp));
4
    }

    public static int f(int[] arr , int i , int j ,int[][] dp){

        if (i >= j) {
            return 0;
        }

        if (i+1 == j) {
            return Math.max(arr[i], arr[j]);
        }

        if (dp[i][j] != 0) {
            return dp[i][j];
        }

        int x = arr[i] + Math.min(f(arr, i+2, j, dp) , f(arr, i+1, j-1, dp));
        int y = arr[j] + Math.min(f(arr, i+1, j-1, dp) , f(arr, i, j-2, dp));

        return dp[i][j] = Math.max(x, y);
    }


}
