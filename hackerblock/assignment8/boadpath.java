package hackerblock.assignment8;

import java.util.Scanner;

/*Take as input N, a number. N is the size of a snakes and ladder board (without any snakes and ladders). Take as input M, a number. M is the number of faces of the dice.

a. Write a recursive function which returns the count of different ways the board can be traveled using the dice. Print the value returned.

b. Write a recursive function which prints dice-values for all valid paths across the board (void is the return type for function).


Input Format
Enter a number N (size of the board) and number M(number of the faces of a dice)


Constraints
M<=100
N<=100
M^N <=10^9


Output Format
Display the number of paths and print all the paths in a space separated manner


Sample Input
3
3
Sample Output
111 12 21 3 
4 */
public class boadpath {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int target = sc.nextInt();
        int face = sc.nextInt();
        


        dice(face, 0, target , 0);

        System.out.println();
        System.out.print(count);
    }
        static int count = 0;

    public static void dice(int face , int curr , int target , int ans){
        
        if(curr > target){
            return;
        }

        if (curr == target) {
            System.out.print(ans + " ");
            count++;
            return;
        }

        for (int i = 1; i <= face ; i++) {
           dice(face, curr+i, target , ans*10+i); 
        }

        
    }
}
