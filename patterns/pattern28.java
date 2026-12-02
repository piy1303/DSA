package patterns;
import java.util.Scanner;
/*
for n=5

*********
**** ****
***   ***
**     **
*       *
**     **
***   ***
**** ****
*********
 
 */
public class pattern28 {
    public static void main(String[] args) {
       
     Scanner sc = new Scanner(System.in);
         int n=sc.nextInt();
    int space=-1;
    int star=n;
    int row=1;

    while (row<=2*n-1) {
        
             //star
        int i=1;
        while (i<=star) {
            System.out.print("*");
            i++;
        }
        //space
        int j=1;
        while (j<=space) {
            System.out.print(" ");
            j++;
        }
        //star
        
        int k=1;
        if (row==1 || row==2*n-1) {
            k=2;
        }
        while (k<=star) {
            System.out.print("*");
            k++;
        }
        //mirror
        if (row<n) {
            space+=2;
            star--;
            
        }
        
        else{
            space-=2;
            star++;
        }

        
        row++;
        
        System.out.println();
    }
        
    }
}
