package graph;

import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.Queue;

public class BFS_ALOGO {
    
    private HashMap<Integer , HashMap<Integer,Integer>> map;

    public BFS_ALOGO (int vertice){
        
        map = new HashMap<>();

        for (int i = 1; i <= vertice; i++) {

            map.put(i, new HashMap<>());

        }

    }


    


    public void AddEdge(int vertice1 , int vertice2 , int cost){

        map.get(vertice1).put(vertice2, cost);
        
        map.get(vertice2).put(vertice1, cost);
        
    }


    public boolean BFS(int src, int des){

        Queue<Integer> q = new LinkedList<>();

        HashSet<Integer> visited = new HashSet<>();

        q.add(src);

        while (!q.isEmpty()) {
            
            //remove
            int r = q.poll();

            //ignore if already visited
            if (visited.contains(r)) continue;

            // mark visited
            visited.add(r);

            //self work
            if (r == des) return  true;
            
            //Add unvisited nrbs
            for (int nrbs : map.get(r).keySet()) {
                
                if (!visited.contains(nrbs))   q.add(nrbs);
                
            }

        }

        
        return false;
        
    }
}
