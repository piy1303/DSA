package String;

public class own_build_string_equality {
    public static void main(String[] args) {
        String s1 = "hello";   
        String s2 = "hello";
        String s3 = "ankit";   
        String s4 = "ankita";
        System.out.println(s1.compareTo(s2));
        
        System.out.println(s3.compareTo(s4));
        
        

    }


    public static boolean equals(String s1 , String s2){
        // java inbuild --> .equals()
        if(s1==s2){
            return true;
        }
        if(s1.length() != s2.length()){
            return false;
        }

        for(int i =0 ; i<s1.length();i++){
            if (s1.charAt(i) != s2.charAt(i)) {
                return false;
            }
        }
        return true;
    }


    public static int lexiographic(String s3 , String s4){
        //java inbuild --> .compareTo()

        if(s3==s4){
            return 0;
        }

        int n = Math.min(s3.length() ,s4.length());

        for(int i =0 ; i<n;i++){
            
            if (s3.charAt(i) != s4.charAt(i)) {
            return s3.charAt(i) - s4.charAt(i);
            }
        }

        return s3.length() - s4.length();

        

    }
}
