package algos;

/*
  
      like  [1 ,2 ,3, 4, 5, 7, 9] 
             |_________| |______|
                 ||         ||
                 \/         \/
    first rev (0,n-k-1)     reverse last k element (n-k , n-1)


 */
import java.util.Scanner;

public class reversal_algorithm {

     public static void main(String[] args) {

        int[] arr = {1,2,3,4,5};
        int k = 2;
        rotate(arr, k);
       

    }
    public static void rotate(int[] arr , int k){
        int n = arr.length;
        k = k%n;

        //starting ke n-k element reverse[0,n-k-1]
       index_to_index(arr, 0, n-k-1);
       
       //last ke k element reverse kerna
       index_to_index(arr, n-k, n-1);

        //all element reverse
        index_to_index(arr, 0, n-1);


        for(int l =0 ; l<arr.length ; l++){
            System.out.print(arr[l] +" ");
        }
        }
    public static void index_to_index(int[] arr ,int i ,int j){
        
        while (i<j) {
            int temp = arr[i];
            arr[i]=arr[j];
            arr[j] =temp;
            i++;
            j--;
        }
        
       

    }
}
