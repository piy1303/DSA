package array;
//two pointer approach
public class reverse {
    public static void main(String[] args) {
        int[] arr = {1,2,3,4,5};
        reverse(arr);
    }


    public static void reverse(int[] arr){
        int i =0;
        int j= arr.length -1;
        while (i<j) {
            int temp = arr[i];
            arr[i]=arr[j];
            arr[j] =temp;
            i++;
            j--;
        }
        int k=0;
            while (k<arr.length) {
                System.out.print(arr[k]);
                k++;
            }
        
    }
}
