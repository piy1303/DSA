package heap;

import java.util.Arrays;
import java.util.PriorityQueue;

public class heap_sort {
    public static void main(String[] args) {
        
        int[] arr = {2,4,5,8,1,6};

        PriorityQueue<Integer> pq = new PriorityQueue<>();

        for (int i = 0; i < arr.length; i++) {
            pq.add(arr[i]);
        }

        int y =0;
        while (!pq.isEmpty()) {
            arr[y++] = pq.poll();
        }
        
        System.out.println(Arrays.toString(arr));
    }
}
