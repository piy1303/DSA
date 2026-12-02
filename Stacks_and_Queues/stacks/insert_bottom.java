package Stacks_and_Queues.stacks;

import java.util.*;

public class insert_bottom {
    public static void main(String[] args) {
        Stack<Integer> st = new Stack<>();

        st.push(10);
        st.push(20);
        st.push(30);
        st.push(40);
        st.push(50);
        
        System.out.println(st);
        insert(st,-7);
        System.out.println(st);

    }

    private static void insert(Stack<Integer> st , int iteam){

        if (st.isEmpty()) {
            st.push(iteam);
            return;
        }

        int x = st.pop();

        insert(st, iteam);
        st.push(x);

    }
}
