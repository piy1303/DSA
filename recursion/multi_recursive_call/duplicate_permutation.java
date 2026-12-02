package recursion.multi_recursive_call;

public class duplicate_permutation {
    public static void main(String[] args) {
        String ques = "abca";
        print(ques, "");
    }

    public static void print(String ques , String ans){

        if (ques.length() == 0) {
            System.out.println(ans);
            return;            
        }

        for (int i = 0; i < ques.length(); i++) {

            char ch = ques.charAt(i);

            if (!Is_present(ques , ch , i+1)) {

            String s1 = ques.substring(0, i);
            String s2 = ques.substring(i+1);
            print(s1+s2 , ans + ch);

            }
           
        }
    }


    public static boolean Is_present ( String str , char ch , int idx){

        for (int i = idx; i < str.length(); i++) {
            if (ch == str.charAt(i)) {
                return true;
            }
        }

        return false;
    }
}
