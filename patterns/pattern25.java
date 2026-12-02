package patterns;
import java.util.Scanner;

public class pattern25 {
    public static void main(String[] args) {
        /*
        for n=4;
                       1        1*2-1
                     2 3 2      2*2-1
                   3 4 5 4 3    3*2-1
                 4 5 6 7 6 5 4  4*2-1
         */

         Scanner sc =new Scanner(System.in);
         int n=sc.nextInt();
        int row=1;
        int count =1;
        int space = n-1;
        int star =1;

        while (row<=n) {
            
            //space
            int j=1;
            while (j<=space) {
                System.out.print("  ");
                j++;
            }
            
            //star
            int i =1;
            int p=count;
            while (i<=star) {
                System.out.printf("%d",p);
             
                if(i<=star/2){
                    p++;
                }
                else{
                    p--;
                }
                i++;
            }

            
            //next line
            System.out.println();
            row++;
            space--;
            count++;
            star+=2;

        }
    }
    
}
