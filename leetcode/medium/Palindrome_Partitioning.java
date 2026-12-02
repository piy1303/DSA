import java.util.ArrayList;
import java.util.List;

public class Palindrome_Partitioning {
    public static void main(String[] args) {
        
        List<String> ll = new ArrayList<>();
        List<String> ans = new ArrayList<>();

    }

    public static void partition(String ques , List<String> ll  , List<List<String>> ans){

        if (ques.length() == 0) {
            // System.out.println(ans);
            ans.add(new ArrayList<>(ll));
            return;
        }

        for (int cut = 1; cut <= ques.length() ; cut++) {
            
            String s = ques.substring(0, cut);
            if (is_palindrome(s)) {
                // partition(ques.substring(cut) , ans + s + "|");
                ll.add(s);
                partition(ques.substring(cut) ,ll,  ans);
                ll.remove(ll.size()-1);
            }
        }

    }

    public static boolean is_palindrome(String s ){

        int i = 0;
        int j = s.length()-1;

        while (i<=j) {

            if (s.charAt(i) != s.charAt(j)) {
                return false;
            }

            i++;
            j--;
        }

        return true;
    }

}

