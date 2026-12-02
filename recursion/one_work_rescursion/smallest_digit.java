package recursion.one_work_rescursion;

public class smallest_digit {
    public static void main(String[] args) {
        int n = 25431;
        System.out.println(small(n, Integer.MAX_VALUE));
    }

    public static int small(int n , int ans){
        if (n ==0) {
            return ans;
        }
        
        ans = Math.min(ans,n%10);

        return small(n/10, ans);
    }

}

