package recursion.one_work_rescursion;
/*Input: "I love code"
Output: 3 */
public class count_words {
    public static void main(String[] args) {
        String s = "I love code";
        System.out.println(count(s, 0));
    }

    public static int count(String s , int i){

        if (i == s.length()) {
            return 1;
        }

        char ch = s.charAt(i);
        if ( ch == ' ') {
            return 1 + count(s, i+1);
        }

        return count(s, i+1);
    }
}
