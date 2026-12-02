package leetcode;
/*
                                                            5. Longest Palindromic Substring

Given a string s, return the longest palindromic substring in s.

 

Example 1:

Input: s = "babad"
Output: "bab"
Explanation: "aba" is also a valid answer.
Example 2:

Input: s = "cbbd"
Output: "bb"
 

Constraints:

1 <= s.length <= 1000
s consist of only digits and English letters.                                                       
 */
public class longest_palindrome_Substring {
    public static void main(String[] args) {
        String s = "babad";
        System.out.println(subString(s));

    }

    public static String subString(String s){
        int longest = 0; 
        int start = 0;
        int end =0;
        for(int i =0;i<s.length() ; i++){
            for(int j=i+1; j<=s.length() ;j++){
                if (isPalindrome(s,i,j)) {
                    int length = j-i;

                    if (longest<length) {
                         start = i;
                         end =j;
                         longest=length;
                    }

                }    
            }
        }

    

        return s.substring(start, end);
    }

    public static boolean isPalindrome(String s , int i , int j){

        int low = i;
        int high =j-1;

        while (low<=high) {
            if (s.charAt(low) != s.charAt(high)) {
                return false;
            }

            low++;
            high--;
        }
        return true;
    }
}
