package leetcode.hard;

import java.util.ArrayDeque;
import java.util.Deque;

public class leetcode239 {

    public static void main(String[] args){
        int[] arr = {1,2,4,7,2,45 ,5,9};
        int k =2;


        
    }

    public static int[] sliding(int[] arr, int k){

        int[] ans = new int[arr.length - k + 1];
        int pointer = 0;

        Deque<Integer> dq = new ArrayDeque<>();

        //1st window ka ans calculate kerna hai
        for (int i = 0; i < k; i++) {
            while (!dq.isEmpty() && arr[dq.getLast()] < arr[i]) {
                dq.removeLast();
            }

            dq.add(i);
        }

        ans[pointer++] = arr[dq.getFirst()];

        for (int i = k; i < ans.length; i++) {

            //grow
            while (!dq.isEmpty() && arr[dq.getLast()] < arr[i]) {
                dq.removeLast();
            }

            dq.add(i);

            //shrink 
            if (dq.getFirst() == i-k) {
                dq.removeFirst();
            }

            //ans calculate
            ans[pointer++] = arr[dq.getFirst()];
        }

        return ans;
        
    }
}