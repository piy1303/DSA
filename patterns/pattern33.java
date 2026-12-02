package patterns;
import java.util.Scanner;

public class pattern33 {
    public static void main(String[] args) {
    /*
    for n=5;
    
                        5 4 3 2 1 0  1 2 3 4 5
                          4 3 2 1 0 1 2 3 4 
                            3 2 1 0 1 2 3 
                              2 1 0 1 2 
                                1 0 1 
                                  0 
                                1 0 1 
                              2 1 0 1 2 
                            3 2 1 0 1 2 3 
                          4 3 2 1 0 1 2 3 4 
                        5 4 3 2 1 0 1 2 3 4 5

      */
    Scanner sc = new Scanner(System.in);
      int n=sc.nextInt();
      int row=1;
      int star=n+1;
      int space = 0;
      int count=n;

      while (row<=2*n+1) {

        //space
        int j=1;
        while (j<=space) {
            System.out.print("  ");
            j++;
        }

        //star
        int i=1;
        int p=count;
        while (i<=star) {
            System.out.printf("%d ",p);
            p--;
            i++;
        }

        //star
        int k=2;
        p=1;
        while (k<=star) {
            System.out.printf("%d ",p);
            k++;
            p++;
        }

        //next line
        if (row<n+1) {
            space++;
            star--;
            count--;
        }
        else{
            space--;
            star++;
            count++;
        }
        System.out.println();
        row++;
        

      }


    }
}
