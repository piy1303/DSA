package patterns;
import java.util.Scanner;

public class pattern34 {
    public static void main(String[] args) {
        /*

        for n=7; space=6
                                    1                      >6
                                2 1   1 2                  >4
                            3 2 1       1 2 3 
                        4 3 2 1           1 2 3 4 
                            3 2 1       1 2 3 
                                2 1   1 2 
                                    1
                                                for n=9;space=8
                                                                1 
                                                            2 1   1 2 
                                                        3 2 1       1 2 3 
                                                    4 3 2 1           1 2 3 4
                                                5 4 3 2 1              1 2 3 4 5
                                                    4 3 2 1          1 2 3 4 
                                                        3 2 1       1 2 3 
                                                            2 1   1 2 
                                                                1


                                                
         */

        
         
         Scanner sc = new Scanner(System.in);
         int n=sc.nextInt();
         int row=1;
         int space= n-1;
         int space1=-1;
         int star=1;
         int count=1;

         while (row<=n) {
            
            //space
            int s=1;
            while (s<=space) {
                System.out.print("  ");
                s++;
            }

            //star
            int i=1;
            int p=count;
            while (i<=star) {
                System.out.printf("%d ",p);
                if (i!=star) {
                    p--;
                }
                
                i++;
            }

            //space
            int j=1;
            while (j<=space1) {
                System.out.print("  ");
                j++;
            }

            //star
            int k=1;
            if (row==1 || row==n) {
                k=star+1;
            }
            while (k<=star) {
                System.out.printf("%d ",p);
                k++;
                p++;
            }

            //mirror
            if (row<n/2+1) {
                space-=2;
                star++;
                space1+=2;
                count++;
            }
            else{
                space+=2;
                star--;
                space1-=2;
                count--;
            }

            //next line
            System.out.println();
            row++;
            
            

         }
    }
}
