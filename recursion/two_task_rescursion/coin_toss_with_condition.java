package recursion.two_task_rescursion;
// ans should not be printed if it has 2 consicutive heads
public class coin_toss_with_condition {
    public static void main(String[] args) {
        int n =4;
 
        cons(n, "");

    }

    // public static void cons(int n , String ans){
        
    //     if (n == 0) {
    //         for (int i = 0; i < ans.length()-1; i++) {
    //             if (ans.charAt(i) == 'H' && ans.charAt(i) == ans.charAt(i+1)) {
    //                 return;
    //             }
    //         }
    //         System.out.println(ans);
    //         return;
    //     }

    //     cons(n-1, ans + "H");
    //     cons(n-1, ans + "T");

    // }

    public static void cons(int n , String ans){
        
        if (n == 0) {
            System.out.println(ans);
            return;
        }

        if (ans.length() == 0 || ans.charAt(ans.length() - 1 ) != 'H') {
            cons(n-1, ans + "H");
        }

        cons(n-1, ans + "T");

    }
}
