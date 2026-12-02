package String;
public class char_is_present {
    public static void main(String[] args) {
        String str = "abcbhjaijai";
        char ch =  'a';
        int i = 2 ;
        System.out.println(Is_present( str , ch , i ) );

    }

    public static boolean Is_present ( String str , char ch , int idx){

        for (int i = idx+1; i < str.length(); i++) {
            if (ch == str.charAt(i)) {
                return true;
            }
        }

        return false;
    }
}
