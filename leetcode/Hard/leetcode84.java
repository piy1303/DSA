package leetcode.Hard;

import java.util.*;

import leetcode.easy.isPower_of_two;

public class leetcode84 {
/*                                      84. Largest Rectangle in Histogram

Given an array of integers heights representing the histogram's bar height where the width of each bar is 1, return the area of the largest rectangle in the histogram.

Example 1:

Input: heights = [2,1,5,6,2,3]
Output: 10

Explanation: The above is a histogram where width of each bar is 1.
The largest rectangle is shown in the red area, which has an area = 10 units.
Example 2:

Input: heights = [2,4]
Output: 4 
*/
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        int[] arr = new int[n];

        for(int i = 0 ; i < n ; i++){
            arr[i] = sc.nextInt();
        }

        Stack<Integer> st = new Stack<>();
        
        int ans =0;

        for(int i =0 ; i< arr.length ; i++){

            while(!st.isEmpty() && arr[i] < arr[st.peek()]){
                
                int right_lower = i;
                int height = arr[st.pop()];

                if(st.isEmpty()){
                    ans = Math.max(ans, height*right_lower);
                }

                else{

                    int left_lower = st.peek();
                    ans = Math.max(ans, height* (right_lower - left_lower-1) );
                } 
            }

            st.push(i);
        }

        int right_lower = arr.length;

        while(!st.isEmpty()){
                
            int height = arr[st.pop()];

            if(st.isEmpty()){
                ans = Math.max(ans, height*right_lower);
            }

            else{
                int left_lower = st.peek();
                ans = Math.max(ans, height* (right_lower - left_lower-1) );
            } 
        }


    }
}
