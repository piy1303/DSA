package leetcode.easy;
/*
                             557. Reverse Words in a String III

Given a string s, reverse the order of characters in each word within a sentence while still preserving whitespace and initial word order.

 

Example 1:

Input: s = "Let's take LeetCode contest"
Output: "s'teL ekat edoCteeL tsetnoc"
Example 2:

Input: s = "Mr Ding"
Output: "rM gniD"
 

Constraints:

1 <= s.length <= 5 * 104
s contains printable ASCII characters.
s does not contain any leading or trailing spaces.
There is at least one word in s.
All the words in s are separated by a single space.
 */
public class reverse_string_3 {
   

    public static String calling(String s){
        String[] arr = s.split(" ");

        int i=0;
        while(i<arr.length){
            arr[i] = reverse(arr[i]);
            i++;
        }

        return String.join(" ", arr);
    }


    public static String reverse(String str){
        char[] ch = str.toCharArray();
        int i = 0;
        int j = ch.length - 1;

        while (i < j) {
            char temp = ch[i];
            ch[i] = ch[j];
            ch[j] = temp;
            i++;
            j--;
        }
        return new String(ch);
    }
}
