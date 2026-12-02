package hackerblock.assignment8;

import java.util.Scanner;

/*Take as input str, a string. a.Write a recursive function which counts the number of times ‘hi’ appears in the string. Print the value returned. b.Write a recursive function which removes all ‘hi’ in the string. Print the value returned. c.Write a recursive function which replaces all ‘hi’ in the string with ‘bye’. Print the value returned.


Input Format
Enter a string


Constraints
None


Output Format
Display the no. of 'hi', string without 'hi' , string in which 'hi' is replaced with 'bye'


Sample Input
abchibi
Sample Output
1
abcbi
abcbyebi */
public class count_remove_replace {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String s = sc.nextLine();

        abc(s, "", "",0);
    }

    public static int count = 0;


    public static void abc(String s , String ans1 , String ans2 , int idx){

        if (idx >= s.length()) {
            System.out.println(count);
            System.out.println(ans1);
            System.out.println(ans2);
            return;
        }


        if (s.charAt(idx) == 'h' && idx + 1 < s.length() && s.charAt(idx+1) == 'i') {
            count++;
            abc(s, ans1 + "" , ans2 + "bye", idx +2);
        }

        else{
            abc(s, ans1 + s.charAt(idx), ans2 + s.charAt(idx), idx+1);
        }
    }
}
