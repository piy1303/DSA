package leetcode.Hard;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/*60. Permutation Sequence

The set [1, 2, 3, ..., n] contains a total of n! unique permutations.

By listing and labeling all of the permutations in order, we get the following sequence for n = 3:

"123"
"132"
"213"
"231"
"312"
"321"
Given n and k, return the kth permutation sequence.

 

Example 1:

Input: n = 3, k = 3
Output: "213"
Example 2:

Input: n = 4, k = 9
Output: "2314"
Example 3:

Input: n = 3, k = 1
Output: "123"
 

Constraints:

1 <= n <= 9
1 <= k <= n!
 
 */
public class leetcode60 {
    public static void main(String[] args) {
        int n =3; int k =3;

        List<String> ll = new ArrayList<>();
        List<List<String>> ans = new ArrayList<>();

        boolean[] seen = new boolean[n];

        permutation(n, ll, ans, seen);

        Collections.sort(ans);

        String s = "";

        for (boolean b : seen) {
            for (boolean c : seen) {
                // kth element ko s mein save ker lo
            }
        }
        return s;

        
       
        
    }

    public static void permutation(int n , List<String> ll, List<List<String>> ans , boolean[] seen){

        if (ll.size() == n) {
            ans.add(new ArrayList(ll));
            return;
        }

        for (int i = 1; i <= n; i++) {
            
            if (seen[i]) continue;

            ll.add(i+"");
            seen[i] = true;

            permutation(n, ll, ans, seen);
                
            ll.remove(ll.size()-1);
            seen[i] = false;
            
        }
    }
}
