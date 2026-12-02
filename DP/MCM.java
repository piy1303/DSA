import recursion.one_work_rescursion.remove_char;
/*
Matrix Chain Multiplication (MCM) — Problem Statement
You are given an array arr[] of size N representing the dimensions of a sequence of matrices.

The \(i\)-th matrix has dimensions:
\[
arr[i-1]\times arr[i]
\] 

Your task is to find the minimum number of scalar multiplications required to multiply the entire chain of matrices.

You can change the order in which matrices are multiplied, but you cannot change their relative order.
Example 1
Input:
arr = [40, 20, 30, 10, 30]


This represents four matrices:
- \(A_1 = 40 \times 20\)
- \(A_2 = 20 \times 30\)
- \(A_3 = 30 \times 10\)
- \(A_4 = 10 \times 30\)
Output:
26000
*/
public class MCM {
    public static void main(String[] args) {
        
    }

    public static int mcm(int[] arr , int i , int j){

        if (i+1 == j) {
            return 0;
        }
        
        int ans = Integer.MAX_VALUE;
        
        for (int k = i+1 ; k < j ; k++) {
            int fs = mcm(arr, i, k);
            int ss = mcm(arr, k, j);

            int res = arr[i] * arr[k] * arr[j];

            ans = Math.min(ans, fs + ss + res);
        }

        return ans ;
    }
}
