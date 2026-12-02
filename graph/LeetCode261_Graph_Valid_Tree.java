package graph;

import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Stack;

public class LeetCode261_Graph_Valid_Tree {
/*
                                        LeetCode 261. Graph Valid Tree


    Problem: Given n nodes labeled from 0 to n - 1 and a list of undirected edges (where edges[i] = [a, b] indicates an edge between nodes a and b), determine whether these edges make up a valid tree.
    Return true if they form a valid tree, otherwise return false.

    Example 1:

    Input:
    n = 5
    edges = [[0,1],[0,2],[0,3],[1,4]]

    Output: true
*/


    public boolean validTree(int n , int[][] edges){

        HashMap<Integer,List<Integer>> map = new HashMap<>();
        
        for (int i = 0; i < edges.length; i++) {
            
            int a = edges[i][0];
            int b = edges[i][1];

            map.get(a).add(b);
            map.get(b).add(a);


        }


        return true;
    
    }

    public boolean DFTT(){

        Stack<Integer> st = new Stack<>();

        HashSet<Integer> visited = new HashSet<>();

        int count =0;

        for (int src : map.keySet()) {
            
            if (visited.contains(src)) continue; //to check multiple component
            
            count++;
            st.push(src);

            while (!st.isEmpty()) {
            
                //remove
                int r = st.pop();

                //ignore if already visited
                if (visited.contains(r)) continue;

                // mark visited
                visited.add(r);

                //self work    
                
                //Add unvisited nrbs
                for (int nrbs : map.get(r).keySet()) {
                
                    if (!visited.contains(nrbs))   st.push(nrbs);
                
                }

            }

        
        }

        if (count==1) {
            return  true;
        }

        return false;


}

}
