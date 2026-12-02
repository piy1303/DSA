package leetcode.easy;
/*
                                                        383. Ransom Note

Given two strings ransomNote and magazine, return true if ransomNote can be constructed by using the letters from magazine and false otherwise.

Each letter in magazine can only be used once in ransomNote.

 

Example 1:

Input: ransomNote = "a", magazine = "b"
Output: false
Example 2:

Input: ransomNote = "aa", magazine = "ab"
Output: false
Example 3:

Input: ransomNote = "aa", magazine = "aab"
Output: true
 

Constraints:

1 <= ransomNote.length, magazine.length <= 105
ransomNote and magazine consist of lowercase English letters.
*/
public class leetcode383 {
    public static void main(String[] args) {
        
    }

    public static boolean contains(String s1 , String s2){
        
        int[] freq1 = new int[26];
        int[] freq2 = new int[26];

        for (int i = 0; i < s1.length(); i++) {
            char ch = s1.charAt(i);
            freq1[ch - 'a']++;
        }

        for (int i = 0; i < s2.length(); i++) {
            char ch = s2.charAt(i);
            freq2[ch-'a']++;
        }

        for (int i = 0; i < freq2.length; i++) {
            if (freq1[i] <= freq2[i]) {
                continue;
            }
            else{
                return false;
            }
        }
  
        return true;
    }
}
