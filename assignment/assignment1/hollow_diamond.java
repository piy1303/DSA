package assignment.assignment1;
/*
    * * * * * * *
    * * *   * * *
    * *       * *
    *           *
    * *       * *
    * * *   * * *
    * * * * * * *
    
    
     * * * * *
     * *   * *                 
     *       *
     * *   * *
     * * * * *

*/
public class hollow_diamond {
    public static void main(String[] args) {
        int n = 7;
        int row = 0;
        int star = n/2 ;
        int space = -1;


        while (row < n) {

            //star
            int i = 1;
            while (i++ <= star) {
                System.out.print("* ");
            }

            //space
            int j=0;
            while (j++ < space) {
                System.out.print("  ");
            }

            //star
            int k = 1;
            if (row==n-1) {
                star -= 2;
            }
            while (k++ <= star) {
                System.out.print("* ");
            }

            if(row==0 || row == n-1){
                System.out.print("* ");
                star++;
            }


            //next line prep
            if(row < n/2){
                star--;
                space += 2;
            }
            else{
                star++;
                space -= 2;
            }

            row++;
            System.out.println();
        }






    }
}
