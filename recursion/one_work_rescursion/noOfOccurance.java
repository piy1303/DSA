package recursion.one_work_rescursion;
/*Input: [1, 2, 2, 3], key = 2
Output: 2 */
public class noOfOccurance {
    public static void main(String[] args) {
        int[] arr = {1, 2, 2, 2, 3};
        int target = 2;
        System.out.println(no(arr, target, 0, 0));
    }

    public static int no(int[] arr , int target , int count , int i){

        if (i == arr.length) {
            return count;
        }

        if (target == arr[i]) {
            count++;
        }

        return no(arr, target, count, i+1);
    }
}
