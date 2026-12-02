package recursion.one_work_rescursion;

public class sumOf_even_digit {
    public static void main(String[] args) {
        int n=124;
        System.out.println(sum(n ,0));
    }

    public static int sum(int n , int sum){

        if (n == 0) {
            return sum;
        }

        int a = n%10;
        if (a%2 == 0) {
            sum += a;
        }
        
        return sum(n/10, sum);
    }
}
