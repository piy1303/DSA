import java.util.ArrayList;
import java.util.List;

public class leetcode22 {
    public static void main(String[] args) {
        int n = 3;
        List<String> ll = new ArrayList<>();
        System.out.println(parantheses( n , 0 , 0 , "" , ll));

    }

    public static List<String> parantheses(int n  , int open , int closed , String s , List<String> list){

        if (open == n && closed == n) {
            list.add(s);
            return list;
        }

        if (open > n || closed > open) {
            return list;
        }

        parantheses(n, open + 1, closed, s + "(" , list);
        parantheses(n, open, closed + 1 , s + ")" , list);

        return list;
    }
}
