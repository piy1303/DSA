package recursion.one_work_rescursion;

public class sumOfDigit {
    public static void main(String[] args) {
        int n = 145;
        System.out.println(sum(n ,0));
    }

    public static int sum(int n , int sum){

        if (n == 0) {
            return sum;
        }

        int f = n%10;
        sum += f;

        return sum(n/10, sum);
    }
}
 