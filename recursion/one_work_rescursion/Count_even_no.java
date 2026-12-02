package recursion.one_work_rescursion;

public class Count_even_no {
    public static void main(String[] args) {
        int[] arr = {1,2,4};

        System.out.println(count(arr, 0 ,0));
    }

    public static int count(int[] arr , int count , int i){

        if (arr.length == i) {
            return count;
        }

        if (arr[i]%2 == 0) {
            count++;
        }

        return count(arr, count, i+1);
    }
}
