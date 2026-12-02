package leetcode.medium;

import java.util.ArrayList;
import java.util.List;

public class phone_combination {
    static String[] key = { "", "", "abc", "def", "ghi", "jkl", "mno", "pqrs", "tuv", "wxyz" };
    public static void main(String[] args) {
        List<String> ll = new ArrayList<>();
    }

    public static void keyPaid(String ques , String ans , List<String> ll){

        if (ques.length() == 0) {
            ll.add(ans);
            return;
        }

        char ch = ques.charAt(0);
        String get = key[ch - '0'];

        for (int i = 0; i < get.length(); i++) {
            keyPaid(ques.substring(1) , ans + get.charAt(i) , ll);
        }
        
    }
}
