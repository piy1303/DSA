package graph;

import java.util.*;

public class DFS_ALGO {
    
    private HashMap<Integer , HashMap<Integer,Integer>> map;

    public DFS_ALGO (int vertice){
        
        map = new HashMap<>();

        for (int i = 1; i <= vertice; i++) {

            map.put(i, new HashMap<>());

        }

    }


    


    public void AddEdge(int vertice1 , int vertice2 , int cost){

        map.get(vertice1).put(vertice2, cost);
        
        map.get(vertice2).put(vertice1, cost);
        
    }


    public boolean DFS(int src, int des){

        Stack<Integer> st = new Stack<>();

        HashSet<Integer> visited = new HashSet<>();

        st.push(src);

        while (!st.isEmpty()) {
            
            //remove
            int r = st.pop();

            //ignore if already visited
            if (visited.contains(r)) continue;

            // mark visited
            visited.add(r);

            //self work
            if (r == des) return  true;
            
            //Add unvisited nrbs
            for (int nrbs : map.get(r).keySet()) {
                
                if (!visited.contains(nrbs))   st.push(nrbs);
                
            }

        }

        
        return false;
        
    }
}
