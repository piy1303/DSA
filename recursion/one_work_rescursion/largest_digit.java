package recursion.one_work_rescursion;

public class largest_digit {
    public static void main(String[] args) {
        int n = 25431;
        System.out.println(big(n, Integer.MIN_VALUE));
    }

    public static int big(int n , int ans){
        if (n ==0) {
            return ans;
        }
        
        ans = Math.max(ans,n%10);

        return big(n/10, ans);
    }
}
