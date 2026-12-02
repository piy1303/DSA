package recursion.one_work_rescursion;
/*Input: [1, 5, 3]
Output: 5 */
public class max {
    public static void main(String[] args) {
        int[] arr = {15, 5, 3 ,8 ,7,12};
        int ans = arr[0];
        System.out.println(max(arr, 0 , ans));
    }

    public static int max(int[] arr , int i , int ans){

        if ( i == arr.length-1) {
            return ans;
        }

        return max(arr, i + 1 , (int)Math.max(arr[i+1], ans));
    }
}
