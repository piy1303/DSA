package recursion.one_work_rescursion;

public class first_occurance {
    public static void main(String[] args) {
        int[] arr = {3,4,2,4,2};
        int item =4;
        System.out.println(first(arr, item, 0));


    }

    public static int first(int[] arr , int item , int i){

        if(i == arr.length){
            return -1;
        }

        if (arr[i] == item){
            return i;
        }

        return first(arr, item, i+1);

    }
}
