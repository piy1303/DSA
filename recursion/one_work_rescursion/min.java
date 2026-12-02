package recursion.one_work_rescursion;
/*Input: [1, 5, 3]
Output: 1 */
public class min {
    public static void main(String[] args) {
        int[] arr = { 5, 3 ,8 ,1,12,0};
        int ans = arr[0];
        System.out.println(min(arr, 0 , ans));
    }

    public static int min(int[] arr , int i , int ans){

        if ( i == arr.length-1) {
            return ans;
        }

        return min(arr, i + 1 , (int)Math.min(ans, arr[i+1]));
    }
}
