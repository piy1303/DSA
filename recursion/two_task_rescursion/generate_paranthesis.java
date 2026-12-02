package recursion.two_task_rescursion;
/*22. Generate Parentheses

Example 1:

Input: n = 3
Output: ["((()))","(()())","(())()","()(())","()()()"]

*/
public class generate_paranthesis {
    public static void main(String[] args) {
        int n = 3;
        parantheses( n , 0 , 0 , "");
    }

    public static void parantheses(int n  , int open , int closed , String s){

        if (open == n && closed == n) {
            System.out.println(s);
            return;
        }

        if (open > n || closed > open) {
            return;
        }

        parantheses(n, open + 1, closed, s + "(");
        parantheses(n, open, closed + 1 , s + ")");
    }
}
