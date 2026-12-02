package leetcode.medium;

import java.util.ArrayList;
import java.util.List;

/*47. Permutations II

Given a collection of numbers, nums, that might contain duplicates, return all possible unique permutations in any order.

Example 1:

Input: nums = [1,1,2]
Output:
[[1,1,2],
 [1,2,1],
 [2,1,1]]
Example 2:

Input: nums = [1,2,3]
Output: [[1,2,3],[1,3,2],[2,1,3],[2,3,1],[3,1,2],[3,2,1]]
 

Constraints:
1 <= nums.length <= 8
-10 <= nums[i] <= 10 */
public class leetcode47 {
    public static void main(String[] args) {
        
        List<Integer> ll = new ArrayList<>();
        List<List<Integer>> ans = new ArrayList<>();

        boolean[] seen = new boolean[nums.length];
        
        permu2(nums, ll, ans, seen);

        return ans;
 
    }

    public static void permu2(int[] arr , List<Integer> ll, List<List<Integer>> ans , boolean[] seen){

        if (ll.size() == arr.length) {
            ans.add(new ArrayList(ll));
        }

        for (int i = 0; i < arr.length; i++) {
            
            if (!Present(arr, i, i+1)) {
                if (seen[i]) continue;
                
                ll.add(arr[i]);

                permu2(arr, ll, ans, seen);

                ll.remove(ll.size()-1);
                seen[i] = false;
        
            }
        }
    }


    public static boolean Present(int[] arr , int idx, int idx1){

        for (int i = idx1 ; i < arr.length; i++) {
            if (arr[i] == arr[idx]) {
                return true;
            }
        }

        return false;
    }
}
