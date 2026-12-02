package leetcode.medium;
/*
 16. 3Sum Closest

Given an integer array nums of length n and an integer target, find three integers in nums such that the sum is closest to target.

Return the sum of the three integers.

You may assume that each input would have exactly one solution.

 

Example 1:

Input: nums = [-1,2,1,-4], target = 1
Output: 2
Explanation: The sum that is closest to the target is 2. (-1 + 2 + 1 = 2).
Example 2:

Input: nums = [0,0,0], target = 1
Output: 0
Explanation: The sum that is closest to the target is 0. (0 + 0 + 0 = 0).
 

Constraints:

3 <= nums.length <= 500
-1000 <= nums[i] <= 1000
-104 <= target <= 104
 */

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class three_sum_closest {
    public static void main(String[] args) {
        
    }

    public static int sum(int[] arr , int target){
        Arrays.sort(arr);

      int result = arr[0] + arr[1] + arr[2];

      for(int i=0;i<arr.length -2 ;i++){

         int left = i+1;
         int right = arr.length-1;

         
         while (left<right) {
            int sum = arr[i] + arr[left] + arr[right];

            if ((int)Math.abs(target - result) > (int)Math.abs(target - sum)) {
                result = sum;
            }

            if (sum == target) {
                return sum;
            }

            else if (sum<target) {
                left++;
            }

            else{
                right--;
            }

         }
      }

      return result;

    }
}

