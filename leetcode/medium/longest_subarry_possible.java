package leetcode.medium;

import java.util.ArrayList;

/*
                                 3. Longest Substring Without Repeating Characters


Given a string s, find the length of the longest substring without duplicate characters.

 

Example 1:

Input: s = "abcabcbb"
Output: 3
Explanation: The answer is "abc", with the length of 3. Note that "bca" and "cab" are also correct answers.
Example 2:

Input: s = "bbbbb"
Output: 1
Explanation: The answer is "b", with the length of 1.
Example 3:

Input: s = "pwwkew"
Output: 3
Explanation: The answer is "wke", with the length of 3.
Notice that the answer must be a substring, "pwke" is a subsequence and not a substring.
 

Constraints:

0 <= s.length <= 5 * 104
s consists of English letters, digits, symbols and spaces.
 

 */
public class longest_subarry_possible {
    public static void main(String[] args) {
        String s ="aabbbccad";
    }

    public static int longest(String s){

        int count =0;
        
        int[] freq =  new int[256];

        int start = 0;
        int end = 0;
        
        while (end<s.length()) {
            //grow
            char ch = s.charAt(end);

            freq[ch]++;

            //shrink
            while (freq[ch] > 1) {
               freq[s.charAt(start)]--;
                start++;
            }

            //ans
            count = Math.max(count,(end-start+1));
            end++;
        }
        return count;
    }
}
