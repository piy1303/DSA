package recursion;
/*n|i|t|i|n|
n|i|t|in|
n|i|ti|n|
n|i|tin|
n|it|i|n|
n|it|in|
n|iti|n|
n|itin|
ni|t|i|n|
ni|t|in|
ni|ti|n|
ni|tin|
nit|i|n|
nit|in|
niti|n|
nitin| */

public class string_all_partition {
    public static void main(String[] args) {

        String ques = "nitin";

        partition(ques, "");

    }

    public static void partition(String ques , String ans){

        if (ques.length() == 0) {
            System.out.println(ans);
            return;
        }

        for (int cut = 1; cut <= ques.length() ; cut++) {
            
            String s = ques.substring(0, cut);
            partition(ques.substring(cut) , ans + s + "|");

        }
    }
}
