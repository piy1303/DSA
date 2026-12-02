package math;
import java.util.Scanner;
public class pascal {
    /*
                                            1 
                                            1 1
                                            1 2 1
                                            1 3 3 1
                                            1 4 6 4 1
                                            1 5 10 10 5 1

                                            in ncr = n is row r is coloumn and column start from zero 
     */
    
    public static void main(String[] args) {
        
   
    Scanner sc = new Scanner(System.in);
    int n= sc.nextInt();
    int row = 0;
    int star = 1;


    while(row<n){

        int i=0;
        int ncr =1;
        while (i<star) {
            System.out.printf("%d ",ncr);
            ncr=((row-i)*ncr)/(i+1);
            i++;
        }
        star++;
        row++;
        System.out.println();
    }
 
}
}


    

