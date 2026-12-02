package methods;

import java.util.Scanner;

public class lcm {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int x= sc.nextInt();
        int y= sc.nextInt();
         System.out.println(lcm(x, y)); 
    }

    public static int lcm(int x ,int y){
        int i =1;
        while (i>0) {
            int number = i%x;
            if (number==0) {
                number = i%y;
                if (number==0) {
                    break;
                }
            }
            i++;
        }
        return i;
    }
}
