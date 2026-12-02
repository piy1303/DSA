package recursion.one_work_rescursion;
/*Input: "xoxo"
Output: "oo" */
public class remove_char {
    public static void main(String[] args) {
        String s = "xoxo";
        System.out.println(remove(s, "", 0));
    }

    public static String remove(String s , String ans , int i){

        if (i == s.length()) {
            return ans;
        }

        char ch = s.charAt(i);
        if (ch == 'x') {
            return remove(s, ans, i+1);
        }

        return remove(s, ans + ch, i +1);
    }
}
