package recursion.one_work_rescursion;

public class printArr_inReverse {
    public static void main(String[] args) {
        int[] arr = {1, 2, 3};
        rev(arr, arr.length-1);

    }

    public static void rev(int[] arr , int i){

        if (i < 0) {
            return;
        }

        System.out.print(arr[i] + " ");

        rev(arr, i-1);
    }
}
