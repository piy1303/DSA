package leetcode.easy;
/*
                                                643. Maximum Average Subarray I

You are given an integer array nums consisting of n elements, and an integer k.

Find a contiguous subarray whose length is equal to k that has the maximum average value and return this value. Any answer with a calculation error less than 10-5 will be accepted.

 

Example 1:

Input: nums = [1,12,-5,-6,50,3], k = 4
Output: 12.75000
Explanation: Maximum average is (12 - 5 - 6 + 50) / 4 = 51 / 4 = 12.75
Example 2:

Input: nums = [5], k = 1
Output: 5.00000
 

Constraints:

n == nums.length
1 <= k <= n <= 105
-104 <= nums[i] <= 104
*/
public class leetcode643 {
    public static void main(String[] args) {
        
    }

    public static double sliding(int[] arr , int k){

        int start = 0;
        int end =0;
        double ans = 0;
        double sum=0;

        while (end<arr.length) {
        
            //grow
            sum += arr[end];
            
            //shrink
            if (end-start+1 > k) {
                sum -= arr[start];
                start++;
            }

            //ans updatation
            if (end - start +1 ==k) {
                 ans = Math.max(ans, sum);
            }
            
            end++;
        }

            return sum/k;
    }
}
