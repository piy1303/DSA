package recursion.one_work_rescursion;
/*Input: 1234
Output: 4 */
public class alternateDigit_sum {
    public static void main(String[] args) {
         int n=234;
        String s=String.valueOf(n);
        System.out.println(sum(s,0));

    }

    public static int len(int n){
        if (n==0) {
            return 0;
        }
        return 1 + len(n/10);
    }

    
    public static int sum2(int n, int ans, int pos) {  

        if (n == 0) {
            return ans;
        }

        if (pos % 2 != 0) {
            ans += n % 10;
        }

        return sum2(n / 10, ans, pos - 1);
    }

    public static int sum(String s,int i){
        if(i>=s.length()){
            return 0;
        }
        int digit=s.charAt(i)-'0';
        return digit+ sum(s,i+2);
    }

}
