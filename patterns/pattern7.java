package patterns;
/* 
* * * * * * * * 
*             *
*             *
*             *
*             *
*             *
*             *
* * * * * * * *
*/

public class pattern7 {
    public static void main(String[] args) {
        int row=1;
        int n=8;
        int star=n;
        int space=0;
        
        for(int k = 1 ; k<=n ; k++){
            System.out.print("* ");
           
        }
        System.out.println();

        while(row<=n-2){
            System.out.print("* ");

            int z = 1; 
            while (z<=n-2) {
                System.out.print("  ");
                z++;
            }

            System.out.print("* ");
            System.out.println();
            row++;
            
        }


        for(int v = 1 ; v<=n ; v++){
            System.out.print("* ");
           
        }







    }
    
}
