package recursion.one_work_rescursion;

public class string_contain_onlyDigit {
    public static void main(String[] args) {
        String s = "1234";

        System.out.println(truee(s, 0));

    }

    public static boolean truee(String s , int i){
        
        if (s.length()==i) {
            return true;
        }

        char ch = s.charAt(i);

        if (ch < 49 || ch > 57) {
            return false;
        }

        return truee(s, i+1);
    }
}
