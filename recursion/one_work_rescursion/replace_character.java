package recursion.one_work_rescursion;

public class replace_character {
    public static void main(String[] args) {
        String s = "cat";
        replace(s, "");
        System.out.println(replace1(s));

    }

    public static void replace(String s , String ans){

        if (s.length() == 0) {
            System.out.println(ans);
            return;
        }

        char ch = s.charAt(0);

        if (ch == 'a') {
            replace(s.substring(1), ans + 'o');
        }

        else{
            replace(s.substring(1), ans + ch);
        }
    }

    public static String replace1(String s){

        if (s.length() == 0) {
            
            return "";
        }

        char ch = s.charAt(0);

        if (ch == 'a') {
            return 'o' + replace1(s.substring(1));
        }

        else{
            return ch + replace1(s.substring(1));
        }
    }

}
