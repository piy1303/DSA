package recursion.one_work_rescursion;

public class isPrime {
    public static void main(String[] args) {
        int n =10;

        System.out.println(prime(n, 2));
    }

    public static boolean prime(int n,int div){

        if (div >= n) {
            return true;
        }

        if (n%div==0) {
            return false;
        }

        return prime(n, div+1);
    }
}
