package assignment;

import java.util.Scanner;

public class Arrays_Linear_Search {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        int n = sc.nextInt();
        int[] arr = new int[n];
        for(int i = 0 ; i<n ; i++){
            arr[i]=sc.nextInt();
        }
        int m = sc.nextInt();

        System.out.println(indexOF(arr, m));
    }

    public static int indexOF (int[] arr , int index) {
        
        for(int i =0 ; i<arr.length ; i++){

            if (arr[i] == index) {
                return i ;
            }
        }
        return -1;
    }

}
