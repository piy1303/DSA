package hackerblock.assignment8;
import java.util.*;
/*Take as input str, a string. Write a recursive function which prints all the words possible by rearranging the characters of this string which are in dictionary order larger than the given string.
The output strings must be lexicographically sorted.


Input Format
Single line input containing a string


Constraints
Length of string <= 10

All characters are unique


Output Format
Display all the words which are in dictionary order larger than the string entered in a new line each. The output strings must be sorted.


Sample Input
cab

Sample Output
cba
Explanation
The possible permutations of string "cab" are "abc" , "acb" ,"bac" , "bca" , "cab" and cba" . Only one of them is lexicographically greater than "cab". We only print "cba". */
public class dictonary_order {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String s = sc.nextLine();

        List<String> ll = new ArrayList<>();

        lexio(s, ll , "" , s);

        Collections.sort(ll);

        for (String c : ll) {
            System.out.println(c);
        }


    }

    public static void lexio(String s , List<String> ll , String ans, String copy){

        if (s.length() == 0) {
            if (great(ans, copy)) {
                ll.add(ans);
            }
            return;
        }

        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);

            String s1 = s.substring(0, i);
            String s2 = s.substring(i+1);
            
            lexio(s1+s2, ll , ans+ch , copy);
            
        }
    }

    public static boolean great(String ans , String copy){

        int i =0;
        while (i <= copy.length()-1) {
            if (ans.charAt(i) > copy.charAt(i)) {
                return true;
            }

            if (ans.charAt(i) < copy.charAt(i)) {
                return false;
            }

            i++;
        }

        return false;
    }
}
