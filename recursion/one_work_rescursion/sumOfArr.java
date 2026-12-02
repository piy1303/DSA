package recursion.one_work_rescursion;

public class sumOfArr {
    public static void main(String[] args) {
        int[] arr ={1,2,3,4};
        int total = 0;

        System.out.println(sum(arr , 0 , total));
    }

    public static int sum(int[] arr , int i , int t){

        if (i == arr.length) {
            return t;
        }

        return sum(arr, i+1, t + arr[i]);
    }
}
