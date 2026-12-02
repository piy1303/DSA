package revision;

import java.util.*;

import recursion.multi_recursive_call.n_queen;

/*
Take as input N, a number. Take N more inputs and store that in an array. Write a recursive function which inverses the array. Print the values of inverted array


Input Format
Enter a number N and take N more inputs


Constraints
None


Output Format
Display the values of the inverted array in a space separated manner


Sample Input
5
0 2 4 1 3
Sample Output
0 3 1 4 2
Explanation
Swap element with index

for eg : element 4 at index 2 becomes element 2 at index 4
*/
public class array1{
    public static void main(String[] args){

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int[] arr = new int[n];

        for (int i = 0; i < arr.length; i++) {
            arr[i] = sc.nextInt();
        }
        
        int i =0;
        int j= n-1;
        if (arr[0] == 0) i++;
    

        while (i < j) {
            

            int temp = arr[i];
            arr[i] = arr[j];
            arr[j] = temp;


            i++; j--;
        }

        for (int j2 = 0; j2 < arr.length; j2++) {
            System.out.print(arr[j2] + " ");            
        }

        
    }
}