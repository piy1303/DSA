package assignment.slidingwindow;
 
import java.util.*;

import wrapper_class.what_is;

/*
Given a string, find the first non-repeating character in it. For example, if the input string is “coding blocks”, then the output should be ‘d’ and if the input string is “coding”, then the output should be ‘c’.


Input Format
The first line contains T denoting the number of testcases. The following T lines contain the string S.


Constraints
String Length <100000


Output Format
For each testcase, print the first non repeating character present in string. Print -1 if there is no non repeating character.


Sample Input
4
codingblocks
abbac
java
ccdd
Sample Output
d
c
j
-1

*/
public class non_repeacting_character {
  
    public static void main(String args[]) {

        Scanner sc = new Scanner(System.in);

        int t = sc.nextInt();

        int i=0;

        while(i<t){

            String s = sc.next();
            nonrepeating(s);
            i++;
        }
    }

    public static void nonrepeating(String s){

        int[] freq = new int[26];

        for (int i = 0; i < s.length(); i++) {
            freq[s.charAt(i)]++;
        }

        for (int i = 0; i < s.length(); i++) {
            if (freq[i] == 1) {
                System.out.println(s.charAt(i));
                return;
            }
        }

        System.out.println(-1);
        
    }
}
