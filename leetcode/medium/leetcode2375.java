package leetcode.medium;

import java.util.Stack;

public class leetcode2375 {
    public static void main(String[] args) {
        
        Stack<Integer> st = new Stack<>();
        String s = "";

        int c = 0;
        int[] ans = new int[s.length()+1];

        for (int i = 0; i <= s.length(); i++) {
            if (i == s.length() || s.charAt(i) == 'I') {
                ans[i] = c++;
                while (!st.isEmpty()) {
                    ans[st.pop()] = c++;
                }
            }
            else{
                st.push(i);
            }
        }
    }
}
