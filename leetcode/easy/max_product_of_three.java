package leetcode.easy;

import java.util.Arrays;

/*
                                                            628. Maximum Product of Three Numbers

Given an integer array nums, find three numbers whose product is maximum and return the maximum product.

 

Example 1:

Input: nums = [1,2,3]
Output: 6
Example 2:

Input: nums = [1,2,3,4]
Output: 24
Example 3:

Input: nums = [-1,-2,-3]
Output: -6
 */
public class max_product_of_three {
    public static void main(String[] args) {
        
    }


    public static int product(int[] arr){

        int n = arr.length - 1;
        Arrays.sort(arr);

        int positive = arr[n] * arr[n-1] * arr[n-2];
        int negative = arr[0] * arr[1] * arr[n];

        return Math.max(positive, negative);
    }
}
