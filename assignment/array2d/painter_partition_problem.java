package assignment.array2d;
import java.util.*;
/*
 Given K painters to paint N boards where each painter takes 1 unit of time to paint 1 unit of boards i.e. if the length of a particular board is 5, it will take 5 units of time to paint the board. Compute the minimum amount of time to paint all the boards.

Note that:

Every painter can paint only contiguous segments of boards.
A board can only be painted by 1 painter at maximum.

Input Format
First line contains K which is the number of painters. Second line contains N which indicates the number of boards. Third line contains N space separated integers representing the length of each board.


Constraints
1 <= K <= 10
1 <= N <= 10
1<= Length of each Board <= 10^8


Output Format
Output the minimum time required to paint the board.


Sample Input
2
2
1 10
Sample Output
10
 */
public class painter_partition_problem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int noOfPainter = sc.nextInt();
        int noOfBoard = sc.nextInt();
        int[] length = new int[noOfBoard];

        for(int i=0;i<noOfBoard;i++){
            length[i]= sc.nextInt();
        }

        int sum=0;
        for(int i=0;i<noOfBoard;i++){
            sum+=length[i];
        }

        System.out.println(binary(length, noOfBoard, noOfPainter, sum));

    }

    public static int binary(int[] length , int noOfBoard,int noOfPainter,int sum){

        int low =0;
        int high = sum;
        int answer = 0;

        while (low<=high) {
            int mid = (low+high)/2;

            if (isPossible(length, noOfBoard, noOfPainter, mid)) {
                answer = mid;
                high = mid -1;
            }
            else{
                low = mid +1 ;
            }
        }
  
        return answer;
    }

    public static boolean isPossible(int[] length , int noOfBoard , int noOfPainter , int mid){

        int time =0;
        int h =0;

        for(int i=0; i<noOfPainter;){

        if (length[i] > mid)
                return false;

        if (time + length[h] <= mid) {
            time += length[h];
            h++;
        }

        else{
            i++;
            time=0;
        }
        if (h+1>noOfPainter) {
            return true;
        }
    }

    return false;
    }

}
