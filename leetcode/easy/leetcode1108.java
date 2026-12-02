package leetcode.easy;
/*
                                            1108. Defanging an IP Address

Given a valid (IPv4) IP address, return a defanged version of that IP address.

A defanged IP address replaces every period "." with "[.]".

 

Example 1:

Input: address = "1.1.1.1"
Output: "1[.]1[.]1[.]1"
Example 2:

Input: address = "255.100.50.0"
Output: "255[.]100[.]50[.]0"
 

Constraints:

The given address is a valid IPv4 address.
*/
public class leetcode1108 {
    public static void main(String[] args) {
        
    }

    public static String ip(String add){

        
        String[] newarr = new String[2*add.length()-1];
        String[] s1 = add.split("\\.");
        int k=0;

        for (int i = 0; i < s1.length; i++) {
            newarr[k] = s1[i];
            k++;
            if(i==s1.length-1){
                break;
            }
            newarr[k] = "[.]";
            k++;
        }

    //    StringBuilder sb = new StringBuilder();
    //     for (String x : newarr) {
    //     sb.append(x);
    //     }
    //     return sb.toString();
        return String.join("", newarr);

    }
}
