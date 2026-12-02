package leetcode.easy;

import java.util.Arrays;

/*
                                            387. First Unique Character in a String

Given a string s, find the first non-repeating character in it and return its index. If it does not exist, return -1.

 

Example 1:

Input: s = "leetcode"

Output: 0

Explanation:

The character 'l' at index 0 is the first character that does not occur at any other index.

Example 2:

Input: s = "loveleetcode"

Output: 2

Example 3:

Input: s = "aabb"

Output: -1

 

Constraints:

1 <= s.length <= 105
s consists of only lowercase English letters.
*/

public class leetcode387{
    public static void main(String[] args) {
        
    }

    public static int unique(String s) {
        
        char[] freq = new char[256];

        int end = 0;

        while (end<s.length()) {
            
            char ch = s.charAt(end);

            freq[ch]++;

            end++;
        }

        for(int i=0;i<s.length();i++){
            char ch1 = s.charAt(i);
            if(freq[ch1] == 1 ){
                return i;
            }
        }
        return -1;
    }
}