package leetcode.medium;
import java.util.*;

/*
                                498. Diagonal Traverse
Given an m x n matrix mat, return an array of all the elements of the array in a diagonal order.

Example 1:

Input: mat = [[1,2,3]
             ,[4,5,6]
             ,[7,8,9]]
Output: [1,2,4,7,5,3,6,8,9]

Example 2:

Input: mat = [[1,2],[3,4]]
Output: [1,2,3,4]


Constraints:

1 <= m, n <= 104
1 <= m * n <= 104
-10^5 <= mat[i][j] <= 10^5

*/
public class diagonal_traverse {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int m = sc.nextInt();
        int n = sc.nextInt();

        int[][] mat = new int[m][n];

        for (int i = 0; i < mat.length; i++) {
            for (int j = 0; j < mat[0].length; j++) {
                mat[i][j] = sc.nextInt();
            }
        }

        int[] ans = digonal(mat);

        for (int i = 0; i < ans.length; i++) {
            System.out.print(ans[i] + " ");
        }
    }

    public static int[] digonal(int[][] arr){
        int row = arr.length;
        int col = arr[0].length;

        int idx =0;

        int[] ans = new int[row*col];

        for (int d = 0; d < row + col - 1 ; d++) {
            int  r , c ;

            if (d < col) {
                r = 0;
                c = d; 
            }

            else{
                r = d -col + 1 ;
                c = col - 1;
            }

            ArrayList<Integer> ll = new ArrayList<>();
            
            while (r>=0 && c>=0) {

                ll.add(arr[r][c]);

                r--;
                c--;
            }

            if (d%2==0) {
                    for(int ele : ll){
                        ans[idx] = ele;
                        idx++;
                    }
                }

                else{
                    Collections.reverse(ll);
                    for(int ele : ll){
                        ans[idx] = ele;
                        idx++;
                    }
                }
        }

        return ans;
    }
}
