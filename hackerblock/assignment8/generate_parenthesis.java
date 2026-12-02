package hackerblock.assignment8;

import java.util.*;

public class generate_parenthesis {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n =sc.nextInt();

        valid(n , 0 ,0 , "");
        
        
        
    }

    public static void valid(int n , int open , int close , String ans){

        if (close == n && open == n){
            System.out.println(ans);
            return;
        }

        if (open > n || close > open) {
            return;
        }

         valid(n, open, close + 1, ans + ')');
        valid(n, open + 1, close, ans + '(');
       
    }
}
