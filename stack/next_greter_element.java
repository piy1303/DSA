package stack;
/*Next Greater Element
Given an array of integers, for each element in the array, find the next greater element (NGE) in the array. The next greater element for an element x is the first element y to the right of x in the array such that y > x. If no such element exists, the NGE for that element is -1.


Input format

The first line contains an integer n, the size of the array.
The second line contains n space-separated integers A[0], A[1], ..., A[n-1].

Output format

Output a single line containing n space-separated integers, where each integer is the next greater element for the corresponding element in the input array. If no greater element exists, output -1.


Example 1

Input

4
4 5 2 10


Output

5 10 10 -1


Explanation

For the first element 4, the next greater element is 5.
For the second element 5, the next greater element is 10.

For the third element 2, the next greater element is 10.
For the fourth element 10, there is no greater element to the right, so the output is -1.

Constraints

1 ≤ n ≤ 106
1 ≤ A[i] ≤ 109 */
import java.util.*;

public class next_greter_element {
    public static void main (String args[]) {
// ye order of n time complexity hai kyuki for loop n element add ker reha aur baki dono while loop n element remover ker reha toh n element pr 2 operation ho reha 
// add and remove to operation on each element (n+n = 2n) aur 2n ko order of n hi kehte hai
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        int[] arr = new int[n];

        int[] ans = new int[n];

        Stack<Integer> st = new Stack<>();

        for(int i = 0 ; i < n ; i++){
            arr[i] = sc.nextInt();
        }

        for(int i =0 ; i< arr.length ; i++){

            while(!st.isEmpty() && arr[i] > arr[st.peek()]){
                ans[st.pop()] = arr[i];
            }

            st.push(i);
        }

        while(!st.isEmpty()){
            ans[st.pop()] = -1;
        }


        for(int i =0 ; i<n ;i++){
            System.out.print(ans[i] + " ");
        }
    }
}
