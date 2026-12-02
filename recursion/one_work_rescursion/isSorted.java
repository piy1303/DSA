package recursion.one_work_rescursion;

public class isSorted {
    public static void main(String[] args) {
        int[] arr = {2,3,4,5,8,7};

        System.out.println(isSort(arr, 0));
    }

    public static boolean isSort(int[] arr , int i){

        if (i==arr.length-1){
            return true;
        }

        if (arr[i] > arr[i+1]) {
            return false;
        }

        return isSort(arr, i+1);
        
    }
}
