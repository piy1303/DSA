package leetcode.medium;

import java.util.ArrayList;
import java.util.List;

/*90. Subsets II

Given an integer array nums that may contain duplicates, return all possible subsets (the power set).

The solution set must not contain duplicate subsets. Return the solution in any order.

Example 1:

Input: nums = [1,2,2]
Output: [[],[1],[1,2],[1,2,2],[2],[2,2]]
Example 2:

Input: nums = [0]
Output: [[],[0]]
  */
public class leetcode90 {
    public static void main(String[] args) {
        List<Integer> ll = new ArrayList<>();
        List<List<Integer>> ans = new ArrayList<>();
        int[] nums = {1,2,2};

        subset2(nums, ll, ans, 0);

        // return ans;
        for (List<Integer> a : ans) {
            System.out.println(a);
        }
    }

    public static void subset2(int[] arr , List<Integer> ll, List<List<Integer>> ans, int idx){

        ans.add(new ArrayList(ll));

        for (int i = idx; i < arr.length; i++) {
            
            if (i > idx && arr[i] == arr[i-1]) continue;

            ll.add(arr[i]);

            subset2(arr, ll, ans, i+1);

            ll.remove(ll.size()-1);

        }


    }
}
