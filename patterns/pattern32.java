package patterns;
import java.util.Scanner;

public class pattern32 {
    public static void main(String[] args) {
        /*
                                                1  
                                                2	2  
                                                3	0	3    
                                                4	0	0	4  
                                                5	0	0	0	5 


                                                1  
                                                2	2  
                                                3	+	3    
                                                4	+	+	4  
                                                5	+	+	+	5
         */

       Scanner sc = new Scanner(System.in);
       int n=sc.nextInt();
       int row =1;
       int star =1;
       int space=-1;
       int count=1;
       

       while (row<=n) {

        //count
        int i=1;
        while (i<=star) {
          System.out.printf("%d\t",count);
          i++;
        }

        //space
        int j =1;
        while (j<=space) {
            System.out.print(0+"\t");
            j++;
        }
        
        int k=1;
        if (row==1) {
            k=2;
        }
        while (k<=star) {
            System.out.printf("%d ",count);
            k++;
        }
        row++;
        space++;
        count++;

        System.out.println();
        
       }




    }
}
