package patterns;
import java.util.Scanner;

public class pattern35 {
    public static void main(String[] args) {
        /*                                      
                                                    for n=5;

                                                        * * * * *
                                                       *       *
                                                      *       *
                                                     *       *
                                                    * * * * *

                                                                                  
         */

        Scanner sc =new Scanner(System.in);
        int n =sc.nextInt();
        int row = 1;
        int space =  n - 1;
        int space1=n-2;
        

        while (row<=n) {
            int star =  1;

             //space
             int j =1;
             while (j<=space) {
                System.out.print(" ");
                j++;   
             }
            
            //star
            int i=1;
            if (row==1 || row == n) {
                star = n;  
            }
            while (i<=star) {
                System.out.print("*");
                i++;
            }

            //space
            
            int k =1;
            if (row==1 || row == n) {
                k = space1+1;
            }
            while (k<=space1) {
                System.out.print(" ");
                k++;
            }

            //star
            int l=1;
            star=1;
            if (row==1 || row==n) {
                star=0;
            }
            while (l<=star) {
                System.out.print("*");
                l++;
            }
           
            //next line
            space--;
            row++;
            System.out.println();
        }


    }
}
