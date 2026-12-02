package recursion.one_work_rescursion;
// a power n
public class power {
    public static void main(String[] args) {
        int a =3;
        int n =3;

        System.out.println(power(a,n));
    }

    public static int power(int a , int n){

        if (n==0) {
            return 1;
        }

        int p = power(a, n-1);
        return p*a;
    }
}
