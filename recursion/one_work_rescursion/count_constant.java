package recursion.one_work_rescursion;


public class count_constant {
    public static void main(String[] args) {
        String s = "code";
        System.out.println(consta(s, 0, 0));
    }

    public static int consta(String s , int i , int count){

        if (i == s.length()) {
            return count;
        }

        char ch = s.charAt(i);
        if (ch != 'a' && ch != 'e' && ch != 'i' && ch != 'o' && ch != 'u') {
            count++;
        }

        return consta(s, i+1, count);

    }
}
