package recursion.one_work_rescursion;
// 5 4 3 2 1
public class reverse_number {
    public static void main(String[] args) {
        int n =5;
        
        System.err.println(n);
        dec(n-1);
    }

    public static void dec(int n){

        if (n==0) {
            return;
        }
        System.out.println(n);
        dec(n-1);
    }
}
