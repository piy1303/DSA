package recursion.one_work_rescursion;
/*Input: "hello"
Output: 5 */
public class length {
    public static void main(String[] args) {
        String s = "hello";
        System.out.println(len(s, "", 0, 0));
    }

    public static int len(String s1 , String s2 , int count , int i){
        
        if (i == s1.length()) {
            return count;
        }

        char ch = s1.charAt(i);
        s2 = ch + s2;
        count++;

        return len(s1, s2, count, i+1);
    }


    public static int len1(String s) {
    if (s.equals("")) {
        return 0;
    }
    
    return 1 + len1(s.substring(1));
    
    }
}
