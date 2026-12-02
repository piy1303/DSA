package hackerblock;

import java.util.Scanner;

import javax.swing.plaf.synth.SynthToggleButtonUI;

/*
                                            Strings-Remove Duplicates

Discuss
Take as input S, a string. Write a function that removes all consecutive duplicates. Print the value returned.


Input Format
String

Constraints
A string of length between 1 to 1000

Output Format
String

Sample Input
aabccba

Sample Output
abcba

Explanation
For the given example, "aabccba", Consecutive Occurrence of a is 2, b is 1, and c is 2.

After removing all of the consecutive occurences, the Final ans will be : - "abcba".
*/
public class remove_string_duplicates {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        String s = sc.next();

        System.out.println(remove(s));
    }

    public static String remove(String s){


        int i =0;
        char[] ch1 = new char[s.length()];
        int k = 0;

        while (i<s.length()) {
            
            char ch = s.charAt(i);

            if (i == s.length()-1) {
                 ch1[k] = ch;
                 break;
            }

            while ( i+1 <s.length() && ch == s.charAt(i+1) ) {
                i++;
            }

            ch1[k] = ch;
            k++;
            i++;
        }


        return new String(ch1 , 0 , k);
    }
    
}
