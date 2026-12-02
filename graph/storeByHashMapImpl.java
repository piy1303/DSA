package graph;
import java.util.HashMap;
import java.util.HashSet;

                                                            
            //  toSolveAnyProblemWays = " remove --> ignore --> marked visited --> self work --> add unvisited number " 

public class storeByHashMapImpl {

    

    private HashMap<Integer , HashMap<Integer,Integer>> map;

    public storeByHashMapImpl(int vertice){
        
        map = new HashMap<>();

        for (int i = 1; i <= vertice; i++) {

            map.put(i, new HashMap<>());

        }

    }


    


    public void AddEdge(int vertice1 , int vertice2 , int cost){

        map.get(vertice1).put(vertice2, cost);
        
        map.get(vertice2).put(vertice1, cost);
        
    }




    public boolean containsEdge(int vertice1 , int vertice2){
        return map.get(vertice1).containsKey(vertice2);
    }

    
    public boolean containsVertex(int vertice1){
        return map.containsKey(vertice1);
    }



    


    public int number_of_Edge (){

        int sum = 0;

        for (int vtx : map.keySet()) {

            sum += map.get(vtx).size();

        }

        return sum / 2;
    }



    


    public void removeEdge(int vertice1 , int vertice2){

        map.get(vertice1).remove(vertice2);
        
        map.get(vertice2).remove(vertice1);
        
    }





    public void removeVertix(int vertix){

        for (int nbrs : map.get(vertix).keySet()) {
            
            map.get(nbrs).remove(vertix);

        }

        map.remove(vertix);

    }

    

    public void display(){

        for (int v : map.keySet() ) {

            System.out.println( v + " : " + map.get(v));
        
        }

    }


    //for "hasPath" question
    public boolean path(int src , int des  , HashSet<Integer> visited){

        if(src == des) return true;

        visited.add(src);

        for ( int nrbs : map.get(src).keySet()) {
            
            if (!visited.contains(nrbs)) {
            
                boolean ans = path(nrbs , des , visited);

                if (ans) return true;
                
            }


        }

        visited.remove(src);

        return false;
    }



    //print "allPath" question
    public void  allPath(int src , int des  , HashSet<Integer> visited , String ans){

        if(src == des){
    
            System.out.println(ans+des) ;
            
            return;
        
        } 

        visited.add(src);

        for ( int nrbs : map.get(src).keySet()) {
            
            if (!visited.contains(nrbs))  allPath(nrbs, des, visited, ans + src + " --> ");
                
        }

        visited.remove(src);




    }

}
