package leetcode.easy;

public class base_seven {
    public static void main(String[] args) {
        
    }

    public static String bse(int n){
        int sum =0;
        int k =0;

        while (n>0) {
            int remainder = n%7;
            sum = sum + remainder * (int)Math.pow(10, k);
            n /= 7;
            k++;
        }

        String s = "" + sum;

        return s;
    }
}
