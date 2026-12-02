package leetcode.medium;

import java.util.ArrayList;
import java.util.List;

/*216. Combination Sum III

Find all valid combinations of k numbers that sum up to n such that the following conditions are true:

Only numbers 1 through 9 are used.
Each number is used at most once.
Return a list of all possible valid combinations. The list must not contain the same combination twice, and the combinations may be returned in any order.

 

Example 1:

Input: k = 3, n = 7
Output: [[1,2,4]]
Explanation:
1 + 2 + 4 = 7
There are no other valid combinations.
Example 2:

Input: k = 3, n = 9
Output: [[1,2,6],[1,3,5],[2,3,4]]
Explanation:
1 + 2 + 6 = 9
1 + 3 + 5 = 9
2 + 3 + 4 = 9
There are no other valid combinations.

Constraints:

2 <= k <= 9
1 <= n <= 60 */
public class leetcode216 {
    public static void main(String[] args) {
        
    }

    public static void combination2(int k , int n , List<Integer> ll , List<List<Integer>> ans , int idx , int cs){

        
        if (cs==n && k == 0) {
            ans.add(new ArrayList<>(ll));
            return;
        }

        if (k==0) {
            return;
        }

        for (int i = idx; i <= 9 ; i++) {
            if (i + cs <= n) {
                ll.add(i);
                combination2(k-1, n, ll , ans, i+1 , cs + i);
                ll.remove(ll.size()-1);
            }
            else{break;}
            
        }

    }
}
