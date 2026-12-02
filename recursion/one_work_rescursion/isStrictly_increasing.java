package recursion.one_work_rescursion;
/*Input: [1, 2, 3]
Output: True */

import assignment.array2d.boolean_matrix;

public class isStrictly_increasing {
    public static void main(String[] args) {
        int[] arr = {1, 2, 3};
        System.out.println(is(arr, 0));
    }

    public static boolean is(int[] arr ,int i){

        if (i==arr.length-1) {
            return true;
        }

        if (arr[i] > arr[i+1]) {
            return false;
        }

        return is(arr, i+1);
    }

}


