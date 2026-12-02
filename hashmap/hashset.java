import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.TreeSet;

public class hashset {
    public static void main(String[] args) {
        
        HashSet<Integer> set = new HashSet<>();

        set.add(1);
        set.add(-22);
        set.add(3);
        set.add(4);
        set.add(-5);
        set.add(6);

        System.out.println(set);


        System.out.println(set.contains(19));
        System.out.println(set.contains(1));


        System.out.println(set.remove(6));
        System.out.println(set.remove(90));

        System.out.println(set + " randomly placed");






        //----------------------------------------------

        TreeSet<Integer> set1 = new TreeSet<>();

        set1.add(1);
        set1.add(-22);
        set1.add(3);
        set1.add(4);
        set1.add(-5);
        set1.add(6);

        System.out.println(set1 + " sorted");


        //----------------------------------------------------------

        LinkedHashSet<Integer> set2 = new LinkedHashSet<>();

        set2.add(1);
        set2.add(-22);
        set2.add(3);
        set2.add(4);
        set2.add(-5);
        set2.add(6);

        System.out.println(set2 + " as we insertred");

        for (int i : set2) {
            System.out.println(i);
        }

    }
}
