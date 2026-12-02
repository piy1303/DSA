package methods;

import java.util.Scanner;

public class replace_zero {
    public static void main(String[] args) {
         Scanner sc = new Scanner(System.in);
        String n= sc.next();
        System.out.println(replace(n));
    }
    public static String replace (String n){
        return n.replace('0','5');
    }
}
