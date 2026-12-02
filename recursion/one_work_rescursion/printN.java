package recursion.one_work_rescursion;
// Input: N = 5
// Output: 1 2 3 4 5
public class printN {
    public static void main(String[] args) {
        int n =5;
        printt(n);
    }

    public static void printt(int n){

        if (n==0) {
            return;
        }
        
        printt(n-1);
        System.out.println(n);


    }
}
