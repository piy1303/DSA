import java.util.Arrays;

public class Super_Egg_Drop {
    public static void main(String[] args) {
        int k =1;
        int n =2;

        int[][] dp = new int[n+1][k+1];
        for (int[] is : dp) {
            Arrays.fill(is, -1);
        }

        System.out.println(egg_drop(n, k, dp));
    }

    public static int egg_drop(int n , int egg , int[][] dp){

        if (n == 0 || n==1 || egg == 1) {
            return n;
        }

        if (dp[n][egg] != -1) {
            return dp[n][egg];
        }

        int ans = Integer.MAX_VALUE;

        for (int floor = 1; floor < n; floor++) {

            int breaked = egg_drop(floor -1 , egg - 1 , dp);
            int nbreaked = egg_drop(n-floor, egg , dp);

            int no_of_trial = Math.max(breaked, nbreaked);

            ans = Math.min(ans, no_of_trial);

        }

        return dp[n][egg] = ans;
    }



    public static int egg_drop(int n , int egg , int[][] dp){

        if (n == 0 || n==1 || egg == 1) {
            return n;
        }

        if (dp[n][egg] != -1) {
            return dp[n][egg];
        }

        int ans = Integer.MAX_VALUE;

        int low = 1;
        int high = n;

        while (low <= high) {
            
            int floor = (low+high)/2;

            int breaked = egg_drop(floor -1 , egg - 1 , dp);
            int nbreaked = egg_drop(n-floor, egg , dp);

            int no_of_trial = Math.max(breaked, nbreaked) + 1;

            ans = Math.min(ans, no_of_trial);

            if (breaked < nbreaked) {
                low = floor + 1;
            }

            else{
                high = floor - 1;
            }
        }

        return dp[n][egg] = ans;
    }
}
