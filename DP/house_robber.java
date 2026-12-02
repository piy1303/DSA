package DP;

import java.util.Arrays;

public class house_robber {
    public static void main(String[] args) {
        int n = 5;
        int[] arr = new int[n];

        int[] dp = new int [n];
        Arrays.fill(dp, -1);
    }


    public static int house_topDown(int[] arr , int i , int[] dp){
// left to right calculate
        if (i >= arr.length) {
            return 0;
        }

        if (dp[i] != -1) {
            return dp[i];
        }

        int rob = arr[i] + house_topDown(arr,i+2,dp);
        int no_rob = house_topDown(arr, i+1,dp);

        return dp[i] = Math.max(rob, no_rob);

    }



    public static int house_topDown2(int[] arr , int i , int[] dp){
//right to left calculate
        if (i < 0) {
            return 0;
        }

        if (dp[i] != -1) {
            return dp[i];
        }

        int rob = arr[i] + house_topDown2(arr,i-2,dp);
        int no_rob = house_topDown2(arr, i-1,dp);

        return dp[i] = Math.max(rob, no_rob);

        
    }


    

    
}
