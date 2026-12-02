package patterns;
import java.util.Scanner;
/*
 
                        1 
                        2 3
                        4 5 6
                        7 8 9 10
                        11 12 13 14 15
 */

public class pattern27 {
    public static void main(String[] args) {
       Scanner sc = new Scanner(System.in);
         int n=sc.nextInt();
       int row =1;
       int star =1;
       int count =1;
       while (row<=n) {
        int i=1;
        while (i<=star) {
          System.out.printf("%d ",count);
          i++;
          count++;
          
        }
        row++;
        star++;

        System.out.println();
        
       }


    }
}
