package leetcode.medium;
import java.util.*;
/*
                                152. Maximum Product Subarray

Given an integer array nums, find a subarray that has the largest product, and return the product.

The test cases are generated so that the answer will fit in a 32-bit integer.

Note that the product of an array with a single element is the value of that element.

 

Example 1:

Input: nums = [2,3,-2,4]
Output: 6
Explanation: [2,3] has the largest product 6.
Example 2:

Input: nums = [-2,0,-1]
Output: 0
Explanation: The result cannot be 2, because [-2,-1] is not a subarray.
 

Constraints:

1 <= nums.length <= 2 * 104
-10 <= nums[i] <= 10
The product of any subarray of nums is guaranteed to fit in a 32-bit integer.
*/

public class leetcode152 {

    public static void main(String[] args) {
        int[] arr ={0,1,2,3,4};

        int res = arr[0];
        int left =1;
        int right =1;
        int n = arr.length-1;


        for (int i = 0; i < arr.length; i++) {
            
            if (left==0) {
                left=1;
            }

            if (right ==0) {
                right =1;
            }

            left *= arr[i];

            right *= arr[n-i];

            res = Math.max(res , Math.max(left,right));
        }

        return res;
        
    }

    
}