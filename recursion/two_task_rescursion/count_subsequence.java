package recursion.two_task_rescursion;

public class count_subsequence {
    public static void main(String[] args) {
        String s = "abc";
        System.out.print("\n" + print(s, ""));
    }

    // static int count = 0;

    // public static void print(String ques , String ans){

    //     if (ques.length() == 0) {
    //         System.out.print(ans +" ");
    //         count++;
    //         return;
    //     }

    //     char ch = ques.charAt(0);
    //     print(ques.substring(1), ans);
    //     print(ques.substring(1), ans + ch);
         
    // }


    public static int print(String ques , String ans){

        if (ques.length() == 0) {
            System.out.print(ans +" ");
            return 1;
        }

        char ch = ques.charAt(0);
        int a =  print(ques.substring(1), ans);
        int b =print(ques.substring(1), ans + ch);

        return a+b;
         
    }
}
