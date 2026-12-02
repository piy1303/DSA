package leetcode.easy;

/*
2011. Final Value of Variable After Performing Operations
Easy
Topics
premium lock icon
Companies
Hint
There is a programming language with only four operations and one variable X:

++X and X++ increments the value of the variable X by 1.
--X and X-- decrements the value of the variable X by 1.
Initially, the value of X is 0.

Given an array of strings operations containing a list of operations, return the final value of X after performing all the operations.

 

Example 1:

Input: operations = ["--X","X++","X++"]
Output: 1
Explanation: The operations are performed as follows:
Initially, X = 0.
--X: X is decremented by 1, X =  0 - 1 = -1.
X++: X is incremented by 1, X = -1 + 1 =  0.
X++: X is incremented by 1, X =  0 + 1 =  1.
Example 2:

Input: operations = ["++X","++X","X++"]
Output: 3
Explanation: The operations are performed as follows:
Initially, X = 0.
++X: X is incremented by 1, X = 0 + 1 = 1.
++X: X is incremented by 1, X = 1 + 1 = 2.
X++: X is incremented by 1, X = 2 + 1 = 3.
Example 3:

Input: operations = ["X++","++X","--X","X--"]
Output: 0
Explanation: The operations are performed as follows:
Initially, X = 0.
X++: X is incremented by 1, X = 0 + 1 = 1.
++X: X is incremented by 1, X = 1 + 1 = 2.
--X: X is decremented by 1, X = 2 - 1 = 1.
X--: X is decremented by 1, X = 1 - 1 = 0.
 

Constraints:

1 <= operations.length <= 100
operations[i] will be either "++X", "X++", "--X", or "X--".
 
Seen this question in a real interview before?
1/5
Yes
No
Accepted
619,878/684.6K
Acceptance Rate
90.5%
*/

public class leetcode2011 {

    public static void main(String[] args) {
        
    }

    public static int ops(String[] s){

        int n =0;

        for (String x : s) {
            char ch = x.charAt(0);
            char ch1 = x.charAt(x.length()-1);

            if (ch=='+' || ch1 =='+') {
                n +=1;
            }

            if (ch=='-' || ch1 =='-') {
                n -= 1;
            }
        }

        return n;
    }
}
