package heap;

import java.util.Arrays;
import java.util.Scanner;

/*
You are actually very busy man. You have a big schedule of activities. Your aim is to do as much as activities as possible.



In the given figure, if you go to date with crush, you cannot participate in the coding contest and you can’t watch the movie. Also if you play DotA, you can’t study for the exam. If you study for the exam you can’t sleep peacefully. The maximum number of activities that you can do for this schedule is 3. 

Either you can

watch movie, play DotA and sleep peacefully (or)
date with crush, play DotA and sleep peacefully
Input
The first line consists of an integer T, the number of test cases. For each test case the first line consists of an integer N, the number of activities. Then the next N lines contains two integers m and n, the start and end time of each activity.

Output
For each test case find the maximum number of activities that you can do.

Constraints
1 ≤ T ≤10
1 ≤ N ≤ 100000
0 ≤ start < end ≤ 1000000

Example
Input
3

3
3 9
2 8
6 9

4
1 7
5 8
7 8
1 8

6
7 9
0 10
4 5
8 9
4 10
5 7

Output:
1
2
3

*/
public class BUSYMAN {

    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        
        pair[] arr = new pair[n];

        for (int i = 0; i < n; i++) {
            int st = sc.nextInt();
            int et =sc.nextInt();
            arr[i] = new pair(st, et);
        }


        Arrays.sort(arr, (a,b) -> a.et - b.et );
        int activitie = 1;
        int end = arr[0].et;

        for (int i = 0; i < arr.length; i++) {
            if (arr[i].st >= end) {
                activitie++;
                end = arr[i].et;
            }
        }

        System.out.println(activitie);

    }


    static class pair{
        
        int st;
        int et;

        public pair(int st , int et){
            this.st = st;
            this.et = et;
        }
    }
    
}
