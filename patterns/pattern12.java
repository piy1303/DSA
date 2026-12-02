package patterns;
public class pattern12 {

    //                  * 
    //                  * *
    //                  * * *
    //                  * * * *
    //                  * * * * *
    //                  * * * *
    //                  * * *
    //                  * *
    //                  *


    public static void main(String[] args) {
   
    




    int n=8;
    int row =1;
    int star=1;
    while (row<=2*n-1) {
       //star
       int i=1;
       while (i<=star) {
        System.out.print("* ");
        i++;
       }

       // mirror
       if (row<n) {
        star++;
       }
       else{
        star--;
       }
       //next line prep
       System.out.println();
       row++;

        
    }





    }
    
}
