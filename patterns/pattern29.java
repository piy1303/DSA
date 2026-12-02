package patterns;
import java.util.Scanner;

public class pattern29 {
    /*
    for n=4
    
                       1           1
                       1 2       2 1  
                       1 2 3   3 2 1
                       1 2 3 4 3 2 1 
     */
    public static void main(String[] args) {
       Scanner sc = new Scanner(System.in);
         int n=sc.nextInt();
        int row=1;
        int star=1;
        int space=2*n-3;
        int count = 1;

        while (row<=n) {
            //star
            count=1;
            int i=1;
            int p=count;
            while (i<=star) {
                System.out.printf("%d ",p);
               
                if(i!=star){
                    p++;
                }
                i++;
            }
            //space
            int j=1;
            while (j<=space) {
                System.out.print("  ");
                j++;
            }
            if(row==n){
                star--;
            }
            //star
            int k=1;
            if (row==n) {
                p--;
            }
            while (k<=star) {
                System.out.printf("%d ",p);
                p--;
                k++;
            }
            //next line
            space-=2;
            System.out.println();
            row++;
            star++;
        }
    }
}
