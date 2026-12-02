package leetcode.medium;

import java.util.ArrayList;
import java.util.List;

/*77. Combinations
Medium
Topics
premium lock icon
Companies
Given two integers n and k, return all possible combinations of k numbers chosen from the range [1, n].

You may return the answer in any order.

 

Example 1:

Input: n = 4, k = 2
Output: [[1,2],[1,3],[1,4],[2,3],[2,4],[3,4]]
Explanation: There are 4 choose 2 = 6 total combinations.
Note that combinations are unordered, i.e., [1,2] and [2,1] are considered to be the same combination.
Example 2:

Input: n = 1, k = 1
Output: [[1]]
Explanation: There is 1 choose 1 = 1 total combination.
 

Constraints:

1 <= n <= 20
1 <= k <= n */
public class leetcode77 {
   
    public static void combination(int[] arr , int k , List<Integer> ll , List<List<Integer>> ans , int idx){

        if (k==0) {
            ans.add(new ArrayList<>(ll));
            return;
        }

        if (idx >= arr.length) {
            return;
        }
        

        for (int i = idx; i < arr.length ; i++) {
            ll.add(arr[i]);
            combination(arr, k-1, ll , ans, i+1);
            ll.remove(ll.size()-1);
        }

    }
}
