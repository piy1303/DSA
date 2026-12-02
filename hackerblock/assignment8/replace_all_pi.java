package hackerblock.assignment8;
import java.util.*;
/*Replace all occurrences of pi with 3.14


Input Format
Integer N, no of lines with one string per line


Constraints
0 < N < 1000
0 <= len(str) < 1000


Output Format
Output result one per line


Sample Input
3
xpix
xabpixx3.15x
xpipippixx

Sample Output
x3.14x
xab3.14xx3.15x
x3.143.14p3.14xx
Explanation
All occurrences of pi have been replaced with "3.14". */
public class replace_all_pi {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        int t = sc.nextInt();
        sc.nextLine();

        while (t-- > 0) {

            String s = sc.nextLine();

            System.out.println(abc(s, "", 0));

        }
    }

    public static String  abc(String s , String ans , int idx){
        
        if (idx >= s.length()) {
            return ans;
        }

        if (idx + 1 < s.length() && s.charAt(idx) == 'p' && s.charAt(idx+1) == 'i') {
            return abc(s, ans + "3.14", idx + 2);
        }

        return abc(s, ans + s.charAt(idx), idx + 1);
    }
}