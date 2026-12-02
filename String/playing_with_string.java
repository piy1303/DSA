package String;

import java.util.Scanner;

public class playing_with_string {
    
    /*
    Playing with Good String
A Good String is a string which contains only vowels (a,e,i,o,u) . Given a string S, print a single positive integer N where N is the length of the longest substring of S that is also a Good String.


Input format

A string 'S' containing only lowercase English letters ('a' to 'z').


Output format

A single positive integer N, where N is the length of the longest sub-string of S that is also a Good String.
If no valid Good String exists, print 0.


Example 1

Input

cbaeicde


Output

3


Explanation

Longest good substring is "aei"


Constraints

Length of string < 10^5
    */
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
	    String s = sc.nextLine();

	   int answer = 0 ;
       int count = 0;

       for(int i=0;i<s.length();i++){
        char ch = s.charAt(i);

        if (Isvovel(ch)) {
            count++;
        }

        else{
            answer = Math.max(answer, count);
            count = 0;
        }
       }
       answer = Math.max(answer, count);

       System.out.println(answer);
    }


    public static boolean Isvovel(char ch){

        if (ch == 'a' || ch == 'e' ||ch == 'i' ||ch == 'o' ||ch == 'u') {
            return true;
        }
        return false;
    }
}
