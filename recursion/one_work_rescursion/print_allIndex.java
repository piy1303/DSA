package recursion.one_work_rescursion;
/*Input: [1, 2, 2], key = 2
Output: 1 2 */
public class print_allIndex {
    public static void main(String[] args) {
        int[] arr = {1, 2, 2};
        int key = 2;

        index(arr, key, 0);
    }

    public static void index(int[] arr , int key , int i){

        if (i == arr.length) {
            return;
        }

        if (arr[i] == key) {
            System.out.println(i);;
        }

        index(arr, key, i+1);
    }
}
