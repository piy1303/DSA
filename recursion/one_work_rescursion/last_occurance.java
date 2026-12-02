package recursion.one_work_rescursion;

public class last_occurance {
    public static void main(String[] args) {
        int[] arr = {3,4,2,4,2};
        int item =2;
        System.out.println(first(arr, item, arr.length-1));


    }

    public static int first(int[] arr , int item , int i){

        if(i < 0){
            return -1;
        }

        if (arr[i] == item){
            return i;
        }

        return first(arr, item, i-1);

    }
}
