package heap;

import java.util.ArrayList;

import array.swap1;

public class implement_complete_binary_tree {
    
    private ArrayList<Integer> ll = new ArrayList<>();

    public void add(int x){
        ll.add(x);
        upheapify(ll.size()-1);
    }

    private void upheapify(int ci){

        int pi = (ci-1)/2;

        if (ll.get(pi) > ll.get(ci)) {
            swap(pi,ci);
            upheapify(pi);
        }

    }

    public int remove(){
        int x = ll.get(0);
        swap(0, ll.size()-1);
        ll.remove(ll.size()-1);

        downheapify(0);

        return x;
    }

    public void downheapify(int pi){
        
        int lci = 2 * pi + 1;
        int rci = 2 * pi + 2;
        int mini = pi;

        if (lci < ll.size() && ll.get(lci) < ll.get(mini)) {
            mini = lci;
        }
        
        if (rci < ll.size() && ll.get(rci) < ll.get(mini)) {
            mini = rci;
        }

        if (mini != pi) {
            swap(pi, mini);
            downheapify(mini);
        }

    }

    public void display(){
        System.out.println(ll);;
    }

    private void swap(int i , int j){

        int ith = ll.get(i);
        int jth = ll.get(j);

        ll.set(i , jth);
        ll.set(j , ith);

    }
}
