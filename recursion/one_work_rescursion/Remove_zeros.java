package recursion.one_work_rescursion;

public class Remove_zeros {
    public static void main(String[] args) {
        int n=1203;
        System.out.println(sum(n ,0,0));
    }

    public static int sum(int n , int sum,int pow){

        if (n == 0) {
            return sum;
        }

        int a = n%10;
        if (a != 0) {
            sum = (int)(sum + a * Math.pow(10, pow));
            pow++;
        }

        return sum(n/10, sum,pow);
    }
}
