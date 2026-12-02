package leetcode.Hard;

import java.util.Stack;

import Stacks_and_Queues.stacks.stack;

public class leetcode85 {
/*                                      85. Maximal Rectangle

Given a rows x cols binary matrix filled with 0's and 1's, find the largest rectangle containing only 1's and return its area.

Example 1:

Input: matrix = [["1","0","1","0","0"],["1","0","1","1","1"],["1","1","1","1","1"],["1","0","0","1","0"]]
Output: 6

Explanation: The maximal rectangle is shown in the above picture.

Example 2:

Input: matrix = [["0"]]
Output: 0

Example 3:

Input: matrix = [["1"]]
Output: 1
 
Constraints:
rows == matrix.length
cols == matrix[i].length
1 <= rows, cols <= 200
matrix[i][j] is '0' or '1'. */

    public static void main(String[] args) {
        
        char[][] mat = { { '1', '0', '1', '0', '0' },{ '1', '0', '1', '1', '1' }, { '1', '1', '1', '1', '1' },{ '1', '0', '0', '1', '0' } };

        int[] arr = new int[mat[0].length];
        int ans = 0;

        for (int i = 0; i < mat.length; i++) {
            for (int j = 0; j < mat[0].length; j++) {
                if (mat[i][j] == '1') {
                    arr[j]++;
                }
                else{
                    arr[j]=0;
                }
            }

            ans = Math.max(ans, Largest_Rectangle(arr) );
        }

        System.out.println(ans);

    }

    public static int Largest_Rectangle(int[] arr){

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

        return ans;
    }

}
