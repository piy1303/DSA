package heap;

import java.util.Collection;
import java.util.Collections;
import java.util.PriorityQueue;

/**
 * priority_queue
 */
public class priority_queue {

    public static void main(String[] args) {
        
        PriorityQueue<Integer> pq = new PriorityQueue<>(); // default -- min heap;

        pq.add(5);
        pq.add(45);
        pq.add(3);
        pq.add(8);

        System.out.println(pq);
        pq.poll();
        System.out.println(pq);



        //for max heap
        PriorityQueue<Integer> pq1 = new PriorityQueue<>(Collections.reverseOrder());

        pq1.add(5);
        pq1.add(45);
        pq1.add(3);
        pq1.add(8);

        System.out.println(pq1);
        pq1.poll();
        System.out.println(pq1);


    }
}