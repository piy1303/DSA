import java.util.ArrayList;
import java.util.List;

import array.arr;
import assignment.array2d.boolean_matrix;
/*Input: bulbs = [10,30,20,10]

Output: [20,30]

Explanation:

The bulbs[0] = 10th light bulb is currently off. We switch it on.
The bulbs[1] = 30th light bulb is currently off. We switch it on.
The bulbs[2] = 20th light bulb is currently off. We switch it on.
The bulbs[3] = 10th light bulb is currently on. We switch it off.
In the end, the 20th and the 30th light bulbs are on.
Example 2:

Input: bulbs = [100,100]

Output: []

Explanation:

The bulbs[0] = 100th light bulb is currently off. We switch it on.
The bulbs[1] = 100th light bulb is currently on. We switch it off.
In the end, no light bulb is on.©leetcode */
public class toogle_light_bubl {
    public static void main(String[] args) {
        
    }

    public static List<Integer> toogle(){
        List<Integer> ll = new ArrayList<>(); 


        boolean[] seen = new boolean[100];

        for (int i = 0 ; i< bulb.size() ; i++) {
            int a = bulb.get(i);

            if (seen[a]) {
                seen[a] = false;
            }
            else{
                seen[a] = true;
            }
        }


        for(int j =0 ;j < seen.length;j++){
            if (seen[j]) {
                ll.add(j);
            }
        }
    }
        
            
    
        
    
}
