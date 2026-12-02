package leetcode.medium;

import java.util.ArrayList;
import java.util.List;

/*78. Subsets

Given an integer array nums of unique elements, return all possible subsets (the power set).

The solution set must not contain duplicate subsets. Return the solution in any order.

Example 1:

Input: nums = [1,2,3]
Output: [[],[1],[2],[1,2],[3],[1,3],[2,3],[1,2,3]]
Example 2:

Input: nums = [0]
Output: [[],[0]]
 

Constraints:

1 <= nums.length <= 10
-10 <= nums[i] <= 10
All the numbers of nums are unique. */
class leetcode78 {

    public static void main(String[] args) {
        int[] arr = {1,2,3};

        List<Integer> ll = new ArrayList<>();
        List<List<Integer>> ans = new ArrayList<>();

        subset(arr, ll, ans, 0);

        for (List<Integer> list : ans) {
            System.out.println(list);
        }



    }

    public static void subset(int[] arr  , List<Integer> ll , List<List<Integer>> ans , int idx){

        ans.add(new ArrayList(ll));
        
        for (int i = idx; i < arr.length; i++) {

            ll.add(arr[i]);

            subset(arr, ll, ans, i+1);

            ll.remove(ll.size()-1);

        }
    }
}