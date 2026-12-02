package recursion.one_work_rescursion;
/*Input: N = 234
Output: 24 */

public class prductOfDigits {
    public static void main(String[] args) {
        int n = 234;
        System.out.println(prod(n));

    }

    public static int prod(int n){

        if (n==0) {
            return 1;
        }

        int a = prod(n/10);
        int f = n%10;
        return f * a;
    }
}
