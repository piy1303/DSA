package graph;

import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.Queue;
import java.util.Stack;

public class BFTAndDFT {
    private HashMap<Integer , HashMap<Integer,Integer>> map;

    public BFTAndDFT (int vertice){
        
        map = new HashMap<>();

        for (int i = 1; i <= vertice; i++) {

            map.put(i, new HashMap<>());

        }

    }


    


    public void AddEdge(int vertice1 , int vertice2 , int cost){

        map.get(vertice1).put(vertice2, cost);
        
        map.get(vertice2).put(vertice1, cost);
        
    }


    public void BFTT(){

        Queue<Integer> q = new LinkedList<>();

        HashSet<Integer> visited = new HashSet<>();

        for (int src : map.keySet()) {
            
            if (visited.contains(src)) continue; //to check multiple component
            
            q.add(src);

            while (!q.isEmpty()) {
            
                //remove
                int r = q.poll();

                //ignore if already visited
                if (visited.contains(r)) continue;

                // mark visited
                visited.add(r);

                //self work
                System.out.println(r + " :: ");
            
                //Add unvisited nrbs
                for (int nrbs : map.get(r).keySet()) {
                
                    if (!visited.contains(nrbs))   q.add(nrbs);
                
                }

            }

        
        }

    }



    public void DFTT(){

        Stack<Integer> st = new Stack<>();

        HashSet<Integer> visited = new HashSet<>();

        for (int src : map.keySet()) {
            
            if (visited.contains(src)) continue; //to check multiple component
            
            st.push(src);

            while (!st.isEmpty()) {
            
                //remove
                int r = st.pop();

                //ignore if already visited
                if (visited.contains(r)) continue;

                // mark visited
                visited.add(r);

                //self work
                System.out.println(r + " :: ");
            
                //Add unvisited nrbs
                for (int nrbs : map.get(r).keySet()) {
                
                    if (!visited.contains(nrbs))   st.push(nrbs);
                
                }

            }

        
        }

}
    

        

}
