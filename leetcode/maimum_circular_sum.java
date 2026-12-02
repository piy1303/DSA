package leetcode;
/*
                        918.  Maximum Circular Sum
 
 */

import java.util.Scanner;

public class maimum_circular_sum {
    public static void main(String[] args) {
       Scanner sc = new Scanner(System.in);
        
        int n = sc.nextInt();

        int[] arr = new int[n];

        for(int i = 0 ; i<n ; i++){
            arr[i]=sc.nextInt();
        }

        System.out.println( maimum_circular_sum(arr));
       

    }



    public static int maimum_circular_sum(int[] arr){
// -1 -2 4 -1 6 - -90
        int linear_max_sum = kedans_algo(arr);
        int total_sum = 0;

        for(int i = 0 ; i< arr.length;i++){
            total_sum += arr[i];
            arr[i] = arr[i] * (-1);
        }

        int circular_sum = total_sum + kedans_algo(arr);

        if (circular_sum == 0) {
            return linear_max_sum;
        }

        return Math.max(linear_max_sum , circular_sum);
         


    }


    public static int kedans_algo(int[] arr){

        int answer = Integer.MIN_VALUE;      
        int sum = 0;
        for(int i = 0 ; i< arr.length;i++){

            sum += arr[i];

            answer = Math.max(answer, sum);  

            if (sum<0) { 
                sum=0;
            }

        }
        return answer;
    }
}
