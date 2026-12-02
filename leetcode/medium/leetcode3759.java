package leetcode.medium;
/*
                                        3759. Count Elements With at Least K Greater Values


You are given an integer array nums of length n and an integer k.

An element in nums is said to be qualified if there exist at least k elements in the array that are strictly greater than it.

Return an integer denoting the total number of qualified elements in nums.

 

Example 1:

Input: nums = [3,1,2], k = 1

Output: 2

Explanation:

The elements 1 and 2 each have at least k = 1 element greater than themselves.
​​​​​​​No element is greater than 3. Therefore, the answer is 2.

Example 2:

Input: nums = [5,5,5], k = 2

Output: 0

Explanation:

Since all elements are equal to 5, no element is greater than the other. Therefore, the answer is 0.

 

Constraints:

1 <= n == nums.length <= 105
1 <= nums[i] <= 109
0 <= k < n
*/

import java.util.Arrays;

public class leetcode3759 {

    public static void main(String[] args) {
        
        int[] arr = {1,2,3};
        int k = 1;

        int count =0;
        

        Arrays.sort(arr);

        for (int i = 0; i < arr.length-1; i++) {
                int sum = arr[i] + k;
                count += count(arr,k,sum);
        }

    }

    public static int count(int[] arr , int k , int sum){

        int low =0;
        int high = arr.length-1;

        while (low<=high) {
            int mid = (low + high)/2;

            if (arr[mid] > sum) {
                return 1;
            }

            else{
                mid = low+1;
            }
        }
        return 0;
    }
}