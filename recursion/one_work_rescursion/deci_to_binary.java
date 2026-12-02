package recursion.one_work_rescursion;

public class deci_to_binary {
    public static void main(String[] args) {
        int n =8;

        System.out.println(binary(n, 0, 0));
    }

    public static int binary(int n , int sum , int pow){

        if (n == 0) {
            return sum;
        }

        int b = n%2;
        sum = (int)(sum + b * Math.pow(10, pow));

        return binary(n/2, sum, pow +1);
    }
}
