package recursion.one_work_rescursion;
/*Input: N = 123
Output: 321 */
public class reverseDigits {
    public static void main(String[] args) {
        int n = 123;
        int sum =0;
        System.out.println(rev(n,sum));
    }

    public static int rev(int n , int sum){
        if (n == 0) {
            return sum;
        }

        int a = n%10;
        sum = a + sum*10;

        return rev(n/10, sum);

    }
}
