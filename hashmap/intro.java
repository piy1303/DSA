import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.TreeMap;

public class intro{
    public static void main(String[] args) {
        
        HashMap<String,Integer> map = new HashMap<>(); // implement with the help of linklist               ------>>>>  O(1)                  --->>> 

        //put
        map.put("piyush", 55);
        map.put("ram", 58);
        map.put("shyam", 75);
        map.put("rachit", 95);
        map.put("mohit", 36);
        map.put("parth",78);

        System.out.println(map);// the order iis random

        //get
        System.out.println(map.get("piyush"));
        System.out.println(map.get("krishna"));
        

        //containskey
        System.out.println(map.containsKey("piyush"));
        System.out.println(map.containsKey("krishan"));


        //remove
        System.out.println(map.remove("parth"));
        System.out.println(map);



        //--------------------------------------------------------------------

        TreeMap<String,Integer> map1 = new TreeMap<>();  // implemented with the help of red-black tree                  ------>>>>  O( log(N) )  depend on height of tree

        //put
        map1.put("piyush", 55);
        map1.put("ram", 58   );
        map1.put("shyam", 75 );
        map1.put("rachit", 95);
        map1.put("mohit", 36 );
        map1.put("parth",78  );

        System.out.println(map1);// lexiographically





        //--------------------------------------------------------------------

        LinkedHashMap<String,Integer> map2 = new LinkedHashMap<>();  // implemented with the help of Double linklist                  ------>>>>  O(1)  depend on height of tree

        //put
        map2.put("piyush", 55);
        map2.put("ram", 58   );
        map2.put("shyam", 75 );
        map2.put("rachit", 95);
        map2.put("mohit", 36 );
        map2.put("parth",78  );

        System.out.println(map2); // in order in which we insert


        for (String s : map2.keySet()) {

            System.out.println(s + " " + map.get(s));
        
        }


    }
}