package assignment;

import java.util.Arrays;
import java.util.Scanner;

public class Squares_of_Sorted_Array {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        for(int k =0 ; k < arr.length ; k++){
           arr[k] = sc.nextInt();
        }
        sorted(arr);
     

    }

    public static void sorted(int[] arr){

        for(int i =0 ; i < arr.length ; i++){
            int square = arr[i]*arr[i];
            arr[i] = square;
        }
        Arrays.sort(arr);

        for(int j =0 ; j < arr.length ; j++){
            System.out.print(arr[j]);
        }
            
        
    }
}
