package recursion.one_work_rescursion;

public class count_zeros {
    public static void main(String[] args) {
        int n=2030;
        System.out.println(sum(n ,0));
    }

    public static int sum(int n , int c){

        if (n == 0) {
            return c;
        }

        int a = n%10;
        if (a == 0) {
            c++;
        }

        return sum(n/10, c);
    }
}

