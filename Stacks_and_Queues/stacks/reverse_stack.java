package Stacks_and_Queues.stacks;

import java.util.Stack;

public class reverse_stack {
    public static void main(String[] args) {
        Stack<Integer> st = new Stack<>();

        st.push(10);
        st.push(20);
        st.push(30);
        st.push(40);
        st.push(50);


    }

    private static void reverse(Stack<Integer> st){

        if (st.isEmpty()) {
            return;
        }

        int x = st.pop();
        
        reverse(st);
        insert(st, x);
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
