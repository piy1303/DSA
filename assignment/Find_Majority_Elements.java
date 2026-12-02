package assignment;
import java.util.Arrays;
/*
You have to given an array A of size N.
Find all the elements which appear more than floor(N/3) times in the given array.
Wait Wait!
There is a condition that you have to do your job in O(N) time complexity and O(1) space complexity.


Input Format
First line contains N ->No. of elements in the array
Second line has N integers denoting the elements of the array A ie A1,A2,A3…….AN.


Constraints
1<=N<=10^7
0<=Ai<=10^9


Output Format
Print a single line containing all the majority elements occurring more than floor(N/3) times in sorted manner.
If there is no majority element then just print "No Majority Elements".


Sample Input
8
2 2 3 1 3 2 1 1 
Sample Output
1 2
Explanation
None
 */
import java.util.Scanner;

public class Find_Majority_Elements {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        int[] arr = new int[n];

        for(int i = 0 ; i<n ; i++){
            arr[i]=sc.nextInt();
        }

        Arrays.sort(arr);
        int k = 1;

        for(int j = 0 ; j < n -1; j++){
            if (arr[j] == arr[j+1]) {
                k++;
            }

            else{
                k=1;
            }

            if (k > n/3) {
                System.out.print(arr[j] + " ");
                k = 1;
                continue;
            }
        }
    }
}
