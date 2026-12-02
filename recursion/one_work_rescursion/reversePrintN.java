package recursion.one_work_rescursion;

public class reversePrintN {
    // Input: N = 5
    // Output: 5 4 3 2 1
    
    public static void main(String[] args) {
        int n = 5;
        printt(n);
    }

    public static void printt(int n){

        if (n==0) {
            return;
        }

        System.out.println(n);
        printt(n-1);
    }
}
