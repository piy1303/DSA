package DP;

public class fibonacchi {
    public static void main(String[] args) {
        
    }

    public static int fib_top_Down(int n, int[] dp){

        if (n == 0 || n ==1) {
            return n;    
        }

        if (dp[n] != 0) {
            return dp[n];
        }

        int f1 = fib_top_Down(n-1,dp);
        int f2 = fib_top_Down(n-2,dp);


        return dp[n] = f1 + f2 ;
    }




    public static int fib_bottom_up(int n){

        int[] dp = new int[n+1];

        dp[0] = 0;
        dp[1] = 1;

        for ( int i = 2; i < dp.length; i++) {
            dp[i] = dp[i-1] + dp[i-2];
        }

        return dp[n];
    }


}
