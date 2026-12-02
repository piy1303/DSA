package patterns;
import java.util.Scanner;

public class pattern000 {
/* 

                                        *
                                       * *
                                     * * * *
                                   * * * * * *
                                     * * * * 
                                       * * 
                                        * 

          
          * 
        * * *
      * * * * *
        * * * 
          *  
           

                                                       *
                                                     * * *
                                                   * * * * *
                                                 * * * * * * *
                                                   * * * * *
                                                     * * *
                                                       *

*/
    public static void main(String[] args) {
    
      Scanner sc =new Scanner(System.in);
    int row=1;
    int n =sc.nextInt();
    int star =1;
    int space=n-1;

    while (row<=2*n-1) {
      //space
      int i=1;
      while (i<=space) {
        System.out.print("  ");
        i++;
      }
      //star
      int j=1;
      while (j<=star) {
        System.out.print("* ");
        j++;
      }
      //mirror
      if(row<n){
        space--;
        star+=2;
      }
      else{
        space++;
        star-=2;
      }
      row++;
      System.out.println();
    }
   
    }
}