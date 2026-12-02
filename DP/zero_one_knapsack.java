import java.util.* ;
import java.io.*; 

public class zero_one_knapsack{
    public static int Main(int[] weight, int[] value, int n, int cap) {

        int[][] dp = new int [ wt.length ] [ cap + 1];

        for(int[]a : dp){
            Arrays.fill(a,-1);
        }

        return knapsack(weight,value,cap,0,dp);
    }

    public static int knapsack(int[] wt , int[] value , int cap , int i, int[][] dp){

        if(i == wt.length || cap == 0){
            return 0;
        }

        if(dp[i][cap] != -1){
            return dp[i][cap];
        }

        int inc = 0, exc =0;

        if(cap >= wt[i]){
            inc = value[i] + knapsack(wt,value,cap-wt[i] , i+1,dp);
        }

        exc = knapsack(wt,value,cap,i+1,dp);

        return dp[i][cap] = Math.max(inc,exc);
    }
}