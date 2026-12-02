package array;

import java.util.Scanner;
// java is always call by value
// in java --> array is --> a class --> which is non-premitive --> stores in heap memory;
public class arr {
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        int length = sc.nextInt();
        int[]  arr  = new int[length];
    
            for(int i=0 ; i<arr.length ; i++){
                arr[i] = sc.nextInt();
            }
            Display(arr);
            
    }

    public static void Display(int[] arr){

        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }
}
