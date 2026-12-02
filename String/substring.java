package String;

public class substring {
    public static void main(String[] args) {
        String s = "hello";
        // System.out.println(s.substring(1,4));
        // System.out.println(s.substring(2));
        lengthwise_substring(s);
        
    }

    public static void allsubstring(String s){

        for(int i =0;i<s.length() ; i++){
            for(int j=i+1; j<=s.length() ;j++){
                System.out.println(s.substring(i, j));
            }
        }
    }

    public static boolean palidrom(String s){

        int i =0;
        int j = s.length()-1;

        while (i<=j) {
            if(s.charAt(i) != s.charAt(j)){
                return false;
            }
            i++;
            j--;
        }

        return true;

    }


    public static  void lengthwise_substring(String s){

        for(int length = 1; length<=s.length();length++){
           
            for(int j = length ; j<=s.length();j++){
                 int i = j - length;
                System.out.println(s.substring(i,j));

            }
            
            
        }

    }
}




/*question: convert string to integer :
 * 
 * inbiult :-       int num = Integer.parseInt(s);
 *                  long num1 = Long.parseLong(s);
 * 
 */