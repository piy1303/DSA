public class wine_stock {
    public static void main(String[] args) {
        
        int[] arr = {1,2,3,2,1};
        int yrs = 1;

        int[][] dp = new int[arr.length][arr.length];

        System.out.println(maximum_profit(arr, 0, arr.length-1 , yrs , dp) );

    }
    

    public static int maximum_profit(int[] wine , int i, int j , int yrs , int[][] dp){

        if (i > j) {
            return 0;
        }


        if (dp[i][j] != 0) {
0            return dp[i][j];
        }

        int f = wine[i] * yrs + maximum_profit(wine, i+1 , j, yrs+1 , dp);
        int l = wine[j] * yrs + maximum_profit(wine, i, j-1, yrs+1 , dp);

        return dp[i][j] = Math.max(f, l);
    }

    //************************************************************************************************************** */

    public static int maximum_profit_BU(int[] wine){

        int[][] dp = new int[wine.length][wine.length];
        int yrs = wine.length;

        for (int i = 0; i < dp.length; i++) {
            dp[i][i] = wine[i] * yrs ;
        }

        yrs--;

        //j-i = gap

        for (int gap = 0; gap < dp.length; gap++) {
            
            for (int j = gap ; j < dp.length; j++) {
                
                int i = j - gap ;

                int f = wine[i] * yrs + dp[i+1][j];
                int l = wine[j] * yrs + dp[i][j-1];

                dp[i][j] = Math.max(f, l);

            }

            yrs--;
        }


        return dp[0][dp.length-1];
    }
}
