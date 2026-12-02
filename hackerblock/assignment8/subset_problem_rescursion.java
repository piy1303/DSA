package hackerblock.assignment8;
/*Take an input N, a number. Take N more inputs and store that in an array. Take an input target, a number

a. Write a recursive function which prints subsets of the array which sum to target.

b. Write a recursive function which counts the number of subsets of the array which sum to target. Print the value returned.


Input Format
Take an input N, a number. Take N more inputs and store that in an array. Take an input target, a number


Constraints
None


Output Format
Display the number of subsets and print the subsets in a space separated manner.


Sample Input
3
1
2
3
3
Sample Output
1 2  3
2
Explanation
Add 2 spaces between 2 subset solutions */
import java.util.*;

public class subset_problem_rescursion {
    public static void main(String args[]) {
        
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        int[] arr = new int[n];

        for (int i = 0; i < arr.length; i++) {
            arr[i] = sc.nextInt();    
        }

        int target = sc.nextInt();

        List<Integer> ll = new ArrayList<>();

    
        sum1(arr, target, 0, ll );

        System.out.println();
        System.out.print(count);
                                      
    }

    static int count = 0;

    public static void sum1(int[] arr , int target , int idx , List<Integer> ll){

    
        if(target == 0){
            for (int x : ll) {
                System.out.print(x + " ");
            }
            System.out.print("  ");
            count++;
            return;
        }

        if(idx == arr.length){
            return;
        }

        for(int i = idx ; i < arr.length ; i++){

            if(arr[i] <= target){
                ll.add(arr[i]);
                sum1(arr , target - arr[i] , i+1 , ll);
                ll.remove(ll.size() - 1);
            }
            
        }

    }

}
