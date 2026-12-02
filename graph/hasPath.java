package graph;

import java.util.HashMap;
import java.util.HashSet;

public class hasPath {
    //path b/w two vertices in a undirected unweighted graph


    public static void main(String[] args) {

        storeByHashMapImpl g = new storeByHashMapImpl(7);

        g.AddEdge(1, 2, 4);
        
        g.AddEdge(1, 4, 2);

        g.AddEdge(3, 2, 5);

        g.AddEdge(3, 4, 1);

        g.AddEdge(5, 4, 7);

        g.AddEdge(5, 6, 3);

        g.AddEdge(5, 7, 8);

        g.AddEdge(6, 7, 9);


        g.display();

        System.out.println();


        //System.out.println(g.path(1, 6, new HashSet<>()));


        
        //g.allPath(1, 6, new HashSet<>(), "");


    }

    
}
