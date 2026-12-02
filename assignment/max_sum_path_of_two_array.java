package assignment;
/*
 Maximum Sum Path in Two Arrays
Hard
Difficulty
116
Submissions
100
Max Points
Status: Not Attempted

0/100 Points
Problem
Submissions
Leaderboard
Discuss
You are provided two sorted arrays. You need to find the sum of the maximum sum path to reach from beginning of any array to end of any of the two arrays. You can switch from one array to another array only at common elements.
link


Input Format
First line contains integer t which is number of test case. For each test case, it contains two integers n and m which is the size of arrays and next two lines contains n and m space separated integers respectively.


Constraints
1<=t<=100 1<=n,m, nums1[i], num2[i]<=100000


Output Format
Print the maximum path Sum.


Sample Input
2
8 8
2 3 7 10 12 15 30 34
1 5 7 8 10 15 16 19
5 4
2 4 5 8 10
4 6 8 9

Sample Output
122
30
Explanation
Test Case1 Explanation :- 122 is sum of 1, 5, 7, 8, 10, 12, 15, 30, 34
 */
import java.util.Scanner;

public class max_sum_path_of_two_array {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int m = sc.nextInt();

        int[] arr1 =new int[n];
        int[] arr2 =new int[n];


        for(int i = 0 ; i<arr1.length ;i++){
            arr1[i]=sc.nextInt();
        }

        for(int j = 0 ;j<arr2.length ;j++){
            arr2[j]=sc.nextInt();
        }



    }



    public static int max_sum_path(int[] arr1 , int[] arr2){

        int i = 0 , j=0 , p=0, q=0;
        int ans =0;

        while (i< arr1.length && j <arr2.length) {
            if (arr1[i] < arr2[j]) {
                i++;
            }

            else if (arr1[i] > arr2[j]) {
                j++;
            }

            else{

                int sum1 = 0;
                for(int k = p ; k<= i ;k++){
                    sum1 += arr1[k];
                }

                int sum2 =0 ;
                for(int k = q ; k<= j ;k++){
                    sum2 += arr2[k];
                }

                ans += Math.max(sum1,sum2);
                i++;
                j++;
                p=i;
                q=j;

            }
        }

        int sum1 = 0;
        while (p<arr1.length) {
            sum1 += arr1[p];
            p++;
        }


        int sum2 = 0;
        while (q<arr2.length) {
            sum1 += arr2[p];
            q++;
        }


        ans += Math.max(sum1, sum2);
        return ans;
    }
}
