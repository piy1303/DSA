package algos;

//for all substring palindrome questions

/* 647. Palindromic Substrings

Given a string s, return the number of palindromic substrings in it.

A string is a palindrome when it reads the same backward as forward.

A substring is a contiguous sequence of characters within the string.

Example 1:

Input: s = "abc"
Output: 3
Explanation: Three palindromic strings: "a", "b", "c".
Example 2:

Input: s = "aaa"
Output: 6
Explanation: Six palindromic strings: "a", "a", "a", "aa", "aa", "aaa".

*/ 
public class axis_orbit {
    public static void main(String[] args) {
        // -- all substring of odd length find? --> all even length + all odd length\

        String s = "naan";

        int total = odd(s) + even(s);

        System.out.println(total);

    }

    public static int odd(String s) {//find all odd length substring which is palindrome
    
        int odd = 0;

        for (int axis = 0; axis < s.length(); axis++) {

            for (int orbit = 0 ; axis - orbit >= 0 && axis + orbit < s.length(); orbit++) {
                
                if (s.charAt(axis-orbit) != s.charAt(axis + orbit)) { // main logic of axis orbit
                    break;
                }

                System.out.println(s.substring(axis - orbit , axis + orbit + 1));
                odd++;

            }

        }

        return odd;
    }

    public static int even(String s) {//find all even length substring which is palindrome
    
        int even = 0;

        for (double axis = 0.5; axis < s.length(); axis++) {

            for (double orbit = 0.5 ; axis - orbit >= 0 && axis + orbit < s.length(); orbit++) {
                
                if (s.charAt((int)(axis-orbit)) != s.charAt((int)(axis + orbit))) { // main logic of axis orbit
                    break;
                }

                System.out.println(s.substring((int)(axis - orbit) , (int)(axis + orbit + 1)));
                even++;

            }

        }

        return even;
        
    }


}
