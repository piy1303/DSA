package leetcode;
/*                            238: PRODUCT OF ARRAY EXCEPT SELF


 Given an integer array nums, return an array answer such that answer[i] is equal to the product of all the elements of nums except nums[i].

The product of any prefix or suffix of nums is guaranteed to fit in a 32-bit integer.

You must write an algorithm that runs in O(n) time and without using the division operation.



Example 1:

Input: nums = [1,2,3,4]
Output: [24,12,8,6]
Example 2:

Input: nums = [-1,1,0,-3,3]
Output: [0,0,9,0,0]
 

Constraints:

2 <= nums.length <= 105
-30 <= nums[i] <= 30
The input is generated such that answer[i] is guaranteed to fit in a 32-bit integer.
 

Follow up: Can you solve the problem in O(1) extra space complexity? (The output array does not count as extra space for space complexity analysis.)

*/

import array.arr;

public class product_array_except_self {
    public static void main(String[] args) {
        int[] arr ={1,2,3,4};
        int[] c = except(arr);
        for(int i =0 ;i< c.length ;i++){
            System.out.print(c[i] + " ");
        }
    }


    public static int[] except(int[] arr){
        int n = arr.length;
        int[] left = new int [n];
        left[0] = 1 ; 

        for(int i=1 ;i<n;i++){
            left[i] = left[i-1] * arr[i-1];
        }


        int[] right = new int[n];
        right[n-1] = 1;

        for(int j=n-2 ;j>=0 ;j--){
            right[j] = right[j+1] * arr[j+1];
        }

        
        for(int k =0 ; k<n ; k++){
            left[k] = left[k] *  right[k];
            
        }

        return left;
    }
}
