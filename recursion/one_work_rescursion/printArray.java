package recursion.one_work_rescursion;

public class printArray {
    public static void main(String[] args) {
        int[] arr = {1,2,3};

        printt(arr, 0);
    }

    public static void printt(int[] arr , int i){

        if (i == arr.length) {
            return;
        }

        System.out.print(arr[i] + " ");

         printt(arr, i+1);
    }
}
