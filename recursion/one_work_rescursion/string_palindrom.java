package recursion.one_work_rescursion;

import assignment.array2d.boolean_matrix;

public class string_palindrom {
    public static void main(String[] args) {
        String s = "madam";
        s= s.toLowerCase();

        System.out.println(ispal(s, 0, s.length()-1));
    }

    public static boolean ispal(String s , int i ,int j){

        if (i == j || i>j) {
            return true;
        }

        if (s.charAt(i) != s.charAt(j)) {
            return false;
        }

        return ispal(s, i+1, j-1);
    }
}
